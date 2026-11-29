import { Navigate, Outlet } from "react-router";
import { useOrder } from "../store/useOrder";
import { useOrderStatus } from "../store/useOrderStatus";
import { useNavigationStore } from "../store/useNavigationStore";
import { useEffect } from "react";
import { useQuery } from "@tanstack/react-query";
import { api } from "@/app/lib/http";

function useValidSession() {
  const sessionId = useOrderStatus((s) => s.sessionId);
  const { data, isPending } = useQuery({
    queryKey: ["session-active", sessionId],
    queryFn: async () =>
      (await api.get<boolean>(`/menu/tables/session/${sessionId}/active`)).data,
    enabled: !!sessionId,
    staleTime: 30_000,
  });

  useEffect(() => {
    if (sessionId && data === false) {
      useOrder.getState().resetorder();
      useOrderStatus.getState().clearOrders();
      useNavigationStore.getState().unBlockNavigation();
    }
  }, [sessionId, data]);

  return { valid: !!sessionId && data === true, loading: !!sessionId && isPending };
}


export function NoSessionGuard() {
  const { valid, loading } = useValidSession();
  if (loading) return null;
  return valid ? <Navigate to="/menu/products" replace /> : <Outlet />;
}

export function DineInGuard() {
    const type = useOrder((state) => state.type);
    return type === "DINE_IN"
        ? <Outlet />
        : <Navigate to="/menu" replace />;
}

export function SessionGuard() {
  const { valid, loading } = useValidSession();
  if (loading) return null;
  return valid ? <Outlet /> : <Navigate to="/accounts/switch" replace />;
}
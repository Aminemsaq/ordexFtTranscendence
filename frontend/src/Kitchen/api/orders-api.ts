import type { Order } from "../kitchen";

export async function getNewOrders(): Promise<Order[]> {
  const response = await fetch(
    "http://localhost:3000/neworders"
  );

  if (!response.ok) {
    throw new Error("Failed to fetch orders");
  }

  return response.json();
}

export async function getAcceptedOrders(): Promise<Order[]> {
  const response = await fetch(
    "http://localhost:3000/acceptedorders"
  );

  if (!response.ok) {
    throw new Error("Failed to fetch orders");
  }

  return response.json();
}

export async function getFinishedOrders(): Promise<Order[]> {
  const response = await fetch(
    "http://localhost:3000/finishedorders"
  );

  if (!response.ok) {
    throw new Error("Failed to fetch orders");
  }

  return response.json();
}
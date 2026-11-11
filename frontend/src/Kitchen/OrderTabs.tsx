import {
  Tabs,
  TabsContent,
  TabsList,
  TabsTrigger,
} from "@/app/components/ui/tabs"
import type { Order } from "./Kitchen";
import { OrderCard } from "./OrderCard";
import { useState, useEffect } from "react";


export function OrderTabs() {
    
	const [orders, setOrders] = useState<Order[]>([]);

    useEffect(() => {
        async function fetchOrders() {
            // try {
                const response = await fetch("http://localhost:3000/api/orders");

            //     if (!response.ok) {
            //         throw new Error("Failed to fetch orders");
            //     }

                const data: Order[] = await response.json();
                setOrders(data);

            // } catch (error) {
            //     console.error(error);
            // }
        }

        fetchOrders();
    }, []);

    return(
        <Tabs defaultValue="New Orders" className="w-auto" >
            <TabsList className="w-auto h-12! bg-gray-300" >
                <TabsTrigger value="New Orders">New</TabsTrigger>
                <TabsTrigger value="Accepted Orders">Accepted</TabsTrigger>
                <TabsTrigger value="Finished Orders">Finished</TabsTrigger>
            </TabsList>
            <TabsContent value="New Orders" className={"grid lg:grid-cols-3 md:grid-cols-2 gap-2"}>
                {/* <OrderCard order={order1} />
                <OrderCard order={order2} />
                <OrderCard order={order4} /> */}

				{orders.map((order)=>(<OrderCard key={order.id} order={order}/>))}


            </TabsContent>
        </Tabs>

    );
}


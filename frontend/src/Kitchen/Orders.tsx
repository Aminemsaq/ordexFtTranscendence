import {TabsContent} from "@/app/components/ui/tabs"
import {useState, useEffect} from "react";
import type { Order } from "./Kitchen";
import {OrderCard} from "./OrderCard";
import {ReceiptText } from "lucide-react";

export function NewOrders(){
    const [orders, setOrders] = useState<Order[]>([]);
    
        useEffect(() => {
            async function fetchOrders() {
                try {
                    const response = await fetch("http://localhost:3000/orders");
    
                    if (!response.ok) {
                        throw new Error("Failed to fetch orders");
                    }
    
                    const data: Order[] = await response.json();
                    setOrders(data);
    
                } catch (error) {
                    console.error(error);
                }
            }
    
            fetchOrders();
        }, []);
    return(
        <>
        {
            !orders.length ?
                    (
                        <TabsContent value="New Orders" className={"mt-50 flex flex-col justify-center items-center"}>
                            <ReceiptText className="text-[#a1a1a1] size-20"/>
                            <h1 className="text-[#a1a1a1] font-bold text-7xl">All caught up</h1>
                            <p className=" text-[#a1a1a1] text-3xl">new orders will appear here automatically</p>

                        </TabsContent>
                    ) : 
                    (
                        <TabsContent value="New Orders" className={"grid lg:grid-cols-3 md:grid-cols-2 gap-2"}>
                            {orders.map((order)=>(<OrderCard key={order.id} order={order}/>))}
                        </TabsContent>
                    )
            }
        </>
    );
}

export function AcceptedOrders(){
    return(
        <TabsContent value="Accepted Orders">
            <p>in work!</p>

        </TabsContent>
    );
}

export function FinishedOrders(){
    return(
        <TabsContent value="Finished Orders">
            <p>in work!</p>

        </TabsContent>
    );
}

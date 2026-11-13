import {TabsContent} from "@/app/components/ui/tabs"
import { useQuery } from "@tanstack/react-query";
import { getAcceptedOrders } from "../api/orders-api";
import {OrderCard} from "../order-card-details/OrderCard";
import {ReceiptText } from "lucide-react";

export function AcceptedOrders(){

    // const { data:orders, isPending, isError, error } = useQuery({
    //     queryFn : () => getAcceptedOrders(),
    //     queryKey : ["AcceptedOrders"],
    // })

    // if (isPending) {
    //     return <p>Loading orders...</p>;
    // }

    // if (isError) {
    //     return <p>{error.message}</p>;
    // }

    // return(
    //     <>
    //     {
    //         !orders.length ?
    //                 (
    //                     <TabsContent value="Accepted Orders" className={"mt-50 flex flex-col justify-center items-center"}>
    //                         <ReceiptText className="text-[#a1a1a1] size-20"/>
    //                         <h1 className="text-[#a1a1a1] font-bold text-7xl">All caught up</h1>
    //                         <p className=" text-[#a1a1a1] text-3xl">new orders will appear here automatically</p>

    //                     </TabsContent>
    //                 ) : 
    //                 (
    //                     <TabsContent value="Accepted Orders" className={"grid lg:grid-cols-3 md:grid-cols-2 gap-2"}>
    //                         {orders.map((order)=>(<OrderCard key={order.id} order={order}/>))}
    //                     </TabsContent>
    //                 )
    //         }
    //     </>
    // );

    return(
        <TabsContent value="Accepted Orders">
            <p>in work!</p>

        </TabsContent>
    );
}
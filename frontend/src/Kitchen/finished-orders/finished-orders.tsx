import { useQuery } from "@tanstack/react-query";
import { getFinishedOrders } from "../api/orders-api";
import {TabsContent} from "@/app/components/ui/tabs";
import {OrderCard} from "../order-card-details/OrderCard";
import {ReceiptText } from "lucide-react";

export function FinishedOrders(){
    // const { data:orders, isPending, isError, error } = useQuery({
    //         queryFn : () => getFinishedOrders(),
    //         queryKey : ["FinishedOrders"],
    //     })
    
    //     if (isPending) {
    //         return (
    //             <TabsContent value="Finished Orders">
    //                 <p>Loading orders...</p>
    //             </TabsContent>
    //             )
    //     }
    
    //     if (isError) {
    //         return (
    //             <TabsContent value="Finished Orders">
    //                 <p>{error.message}</p>
    //             </TabsContent>
    //         )
    //     }
    
    // return(
    //     <>
    //     {
    //         !orders.length ?
    //                 (
    //                     <TabsContent value="Finished Orders" className={"mt-50 flex flex-col justify-center items-center"}>
    //                         <ReceiptText className="text-[#a1a1a1] size-20"/>
    //                         <h1 className="text-[#a1a1a1] font-bold text-7xl">All caught up</h1>
    //                         <p className=" text-[#a1a1a1] text-3xl">Finished Orders will appear here automatically</p>

    //                     </TabsContent>
    //                 ) : 
    //                 (
    //                     <TabsContent value="Finished Orders" className={"grid lg:grid-cols-3 md:grid-cols-2 gap-2"}>
    //                         {orders.map((order)=>(<OrderCard key={order.id} order={order}/>))}
    //                     </TabsContent>
    //                 )
    //         }
    //     </>
    // );
    return(
        <TabsContent value="Finished Orders">
            <p>in work!</p>

        </TabsContent>
    );
}

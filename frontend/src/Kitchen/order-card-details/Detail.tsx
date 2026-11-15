import { Button } from "@/app/components/ui/button";
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogHeader,
  DialogTitle,
  DialogTrigger,
  DialogFooter,
  DialogClose
} from "@/app/components/ui/dialog";
import {Utensils, PaperBag } from "lucide-react";
import type { Order } from "../kitchen";
import { ScrollArea } from "@/app/components/ui/scroll-area";
import { cn } from "cn";


////////
// const updateOrder = async (order: Order) => {
//     try {
//         const response = await fetch(
//             `http://localhost:3000/orders/${order.id}`,
//             {
//                 method: "PUT",
//                 headers: {
//                     "Content-Type": "application/json"
//                 },
//                 body: JSON.stringify(order)
//             }
//         );

//         if (!response.ok) {
//             throw new Error("Failed to update order");
//         }

//         const updatedOrder = await response.json();

//         console.log("Order updated:", updatedOrder);

//         return updatedOrder;

//     } catch (error) {
//         console.error("Error updating order:", error);
//     }
// };

// const handleStatusChange = async (order: Order) => {

//     const newStatus =
//         order.status === "NEW" ? "ACCEPTED" : "FINISHED";

//     const updatedOrder = {
//         ...order,
//         status: newStatus
//     };

//     await updateOrder(updatedOrder);
//     window.location.reload();
// };



////////

interface OrderElmProps{
    order:Order
}

interface OrderListProps {
  items: Order["items"];
}

function DetailList({ items }: OrderListProps) {
    return (
        <div>
            {items.map((item, index) => (
                <div key={index} className="flex items-center gap-1.5 p-1">
                    <div className="border rounded-sm w-8 h-8 flex items-center justify-center font-bold bg-muted">
                        {item.quantity}x
                    </div>

                    <div>
                        <p className="font-bold">{item.name}</p>

                        {item.note && (
                            <p className="text-sm text-muted-foreground">
                                Note: {item.note}
                            </p>
                        )}
                    </div>
                </div>
            ))}
        </div>
    );
}

export default function Detail({ order }: OrderElmProps) {

    const cardColor:string = order.orderType === "TAKEAWAY" ? "bg-[#6EF0C2] text-[#075748]" : "bg-[#5EB1FB] text-[#123D68]";

    return (
        <Dialog>

			<DialogTrigger render={<Button className={"w-full bg-green-500 hover:bg-green-500 hover:opacity-80 cursor-pointer"}>
                {/* changing the card button text according to the order status */}
                {order.status == "IDLE" ? "Accept" : order.status == "ACCEPTED" ? "Mark Finished" : "See Details"}
                </Button>}/>

            <DialogContent showCloseButton={false}>

                <div className="flex items-center justify-between px-3 pt-3">
                    
					<DialogHeader>
                        <DialogTitle className="font-bold">
                            Order #{order.id}
                        </DialogTitle>

                        <DialogDescription>
                            Complete order details
                        </DialogDescription>
                    </DialogHeader>

                    <div className={cn("border rounded-sm p-1.5 flex items-center gap-1 font-bold", cardColor)}>
                        {order.orderType === "TAKEAWAY" ? <PaperBag size={16}/> : <Utensils size={16}/>}
                        {order.orderType}
                    </div>
                </div>

                <hr  />

				<ScrollArea className={"h-72"}>
                    <DialogDescription className={"font-bold"}>Orders Items</DialogDescription>
                    <DetailList items={order.items} />
                    {/* to add supplement */}
				</ScrollArea>


                <DialogFooter>
                    <div className="flex w-full items-center gap-1.5 p-1">
                        {order.status != "FINISHED" && (
                            <Button onClick={() => console.log(order)}
                                className="flex-1 bg-green-500 hover:bg-green-500 hover:opacity-80 cursor-pointer">
                                {order.status == "IDLE" ? "Confirm" : "Finish"}
                            </Button>
                        )}

                        <DialogClose render={<Button className="flex-1 text-black bg-gray-200 hover:bg-gray-200 hover:opacity-80 cursor-pointer">Close</Button>} />
                            
                    </div>
                </DialogFooter>
            </DialogContent>
        </Dialog>
    );
}

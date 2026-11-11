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
import type { Order } from "./Kitchen";
import { ScrollArea } from "@/app/components/ui/scroll-area";
import { cn } from "cn";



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

			<DialogTrigger render={<Button className={"w-full bg-green-500 hover:bg-green-500 hover:opacity-80 cursor-pointer"}>Accept</Button>}/>

            <DialogContent showCloseButton={false}>

                <div className="flex items-center justify-between p-3">
                    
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

                <hr className="mx-3" />

				<ScrollArea className={"h-72"}>
                    <DetailList items={order.items} />
				</ScrollArea>


                <DialogFooter>
                    <div className="flex w-full items-center gap-1.5 p-1">
                        <Button className="flex-1 bg-green-500 hover:bg-green-500 hover:opacity-80 cursor-pointer">
                            Confirm
                        </Button>

                        {/* <DialogClose className="flex-1 rounded-md border border-input bg-background hover:bg-accent hover:text-accent-foreground h-9 px-4 py-2 text-sm font-medium">
                            Close
                        </DialogClose> */}
                        <DialogClose render={<Button variant={"secondary"} className="flex-1 bg-gray-200 cursor-pointer">Close</Button>} />
                            
                    </div>
                </DialogFooter>
            </DialogContent>
        </Dialog>
    );
}

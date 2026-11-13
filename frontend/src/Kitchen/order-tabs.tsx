import {Tabs,TabsList,TabsTrigger} from "@/app/components/ui/tabs"
import { NewOrders } from "./new-orders/new-orders";
import { AcceptedOrders } from "./accepted-orders/accepted-orders";
import { FinishedOrders } from "./finished-orders/finished-orders";

export function OrderTabs() {

    return(
        <Tabs defaultValue="New Orders" className="w-auto" >
            <TabsList className="w-auto h-12! bg-gray-300" >
                <TabsTrigger value="New Orders">New</TabsTrigger>
                <TabsTrigger value="Accepted Orders">Accepted</TabsTrigger>
                <TabsTrigger value="Finished Orders">Finished</TabsTrigger>
            </TabsList>

            <NewOrders />
            <AcceptedOrders />
            <FinishedOrders />

        </Tabs>

    );
}


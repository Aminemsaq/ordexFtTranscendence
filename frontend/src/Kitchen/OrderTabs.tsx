import {Tabs,TabsList,TabsTrigger} from "@/app/components/ui/tabs"
import { NewOrders } from "./newOrders/NewOrders";
import { AcceptedOrders } from "./acceptedOrders/AcceptedOrders";
import { FinishedOrders } from "./finishedOrders/FinishedOrders";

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


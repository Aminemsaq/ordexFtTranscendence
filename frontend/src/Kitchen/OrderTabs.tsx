import {
  Tabs,
  TabsContent,
  TabsList,
  TabsTrigger,
} from "@/app/components/ui/tabs"
import type { Order } from "./Kitchen";
import { OrderCard } from "./OrderCard";


export function OrderTabs() {
    const order1: Order = {
            id: 1,
            orderType: "DINE-IN",
            items: [
                {
                    name: "Pesto Pasta",
                    quantity: 1,
                    note: "Gluten-free pasta"
                },
                {
                    name:"Tomato Soup",
                    quantity: 1,
                    note: null
                },
                {
                    name:"Side Garden Salad",
                    quantity: 1,
                    note: null
                }]
        }

    const order2: Order = {
		id: 2,
		orderType: "TAKEAWAY",
		items: [
			{
        		name: "Spicy Chicken Wrap",
        		quantity: 2,
        		note: "One wrap mild, please label"
    		},
    		{
    		    name:"Lemonade",
    		    quantity: 2,
    		    note: null
    		},
    		{
    		    name:"Chocolate Brownie",
    		    quantity: 1,
    		    note: "Warm if possible"
    		},
            {
                name:"Side Garden Salad",
                quantity: 1,
                note: null
            }
            ]
	}

    const order4: Order = {
		id: 4,
		orderType: "TAKEAWAY",
		items: [
			{
        		name: "Classic Burger",
        		quantity: 3,
        		note: "No onions — extra sauce"
    		},
			{
    		    name:"Garlic Bread",
    		    quantity: 1,
    		    note: "lorem ipsum lorem ipsum"
    		},
    		{
    		    name:"French Fries",
    		    quantity: 2,
    		    note: "lorem ipsum lorem ipsum"
    		},
			{
    		    name:"Onion Rings",
    		    quantity: 1,
    		    note: "lorem ipsum lorem ipsum"
    		},
    		{
    		    name:"Coca-Cola",
    		    quantity: 1,
    		    note: "lorem ipsum lorem ipsum"
    		},
			{
    		    name:"Garlic Bread",
    		    quantity: 1,
    		    note: "lorem ipsum lorem ipsum"
    		},
    		{
    		    name:"French Fries",
    		    quantity: 2,
    		    note: "lorem ipsum lorem ipsum"
    		},
			{
    		    name:"Onion Rings",
    		    quantity: 1,
    		    note: "lorem ipsum lorem ipsum"
    		},
			{
    		    name:"Garlic Bread",
    		    quantity: 1,
    		    note: "lorem ipsum lorem ipsum"
    		}]
        }

    return(
        <Tabs defaultValue="New Orders" className="w-auto" >
            <TabsList className="w-auto h-12! bg-gray-300" >
                <TabsTrigger value="New Orders">New</TabsTrigger>
                <TabsTrigger value="Accepted Orders">Accepted</TabsTrigger>
                <TabsTrigger value="Finished Orders">Finished</TabsTrigger>
            </TabsList>
            <TabsContent value="New Orders" className={"grid lg:grid-cols-3 md:grid-cols-2 gap-2"}>
                <OrderCard order={order1} />
                <OrderCard order={order2} />
                <OrderCard order={order4} />


            </TabsContent>
        </Tabs>

    );
}


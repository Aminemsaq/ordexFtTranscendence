// import { Button } from "@/app/components/ui/button";
import DigitalClock from "./DigitalClock";
import OrdexLogo from "./OrdexLogo";
// import { OrderCard } from "./OrderCard";
// import { useState } from "react";

import {OrderTabs} from "./OrderTabs"

interface Item {
    name:string,
    quantity:number,
    note:string | null
}

export interface Order {
    id: number;
	orderType: string;
	items: Item[]
}


export function Kitchen() {

	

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
    		}]
	}

	const order3: Order = {
		id: 3,
		orderType: "DINE-IN",
		items: [
			{
        		name: "Crispy Fish Sandwich",
        		quantity: 1,
        		note: "Tartar sauce on side"
    		},
    		{
    		    name:"Onion Rings",
    		    quantity: 1,
    		    note: null
    		}]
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
    		},
    		{
    		    name:"French Fries",
    		    quantity: 2,
    		    note: "lorem ipsum lorem ipsum"
    		},
			{
    		    name:"Onion Rings",
    		    quantity: 1,
    		    note: "lorem ipsum"
    		}]
	}


	return (
		<>
		
		<div className="px-4 sm:px-6 md:px-8 lg:px-12 xl:px-16 flex justify-between items-center mb-2">
				<OrdexLogo />
				
				<div className="flex flex-col items-end">
					<DigitalClock className="text-2xl font-mono font-bold tabular-nums"/>
					<p className="text-xs text-muted-foreground">
      					CURRENT TIME
    				</p>
				</div>
				
			</div>
		<main className="px-4 sm:px-6 md:px-8 lg:px-12 xl:px-16 min-h-screen bg-gray-100">
			

			<hr />

			<div className="mt-5 mb-1">
				<h1 className="text-5xl font-bold">
					Kitchen Orders
				</h1>
				<p className="text-sm text-muted-foreground">Review incoming tickets and keep service moving.</p>
			</div>

			{/* <div className="border rounded-sm p-3 grid grid-cols-3 gap-4">
				<Button onClick={()=>{
					setNewOrder(!newOrder);console.log(newOrder)}}>
						New Orders
				</Button>
				<Button>Accepted Orders</Button>
				<Button>Finished Orders</Button>
			</div>

			
			<div className="grid lg:grid-cols-3 md:grid-cols-2 gap-2">
				{newOrder && (
						<>
						{[order1, order3, order4].map((order) => (
							<OrderCard key={order.id} order={order} />
						))}
						</>
						)}

			</div> */}
						
			<OrderTabs />
		</main>
		</>
	);
}

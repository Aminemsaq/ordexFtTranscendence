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

	return (
		<>
		
		<header className="px-4 sm:px-6 md:px-8 lg:px-12 xl:px-16 py-2.5 flex justify-between items-center mb-2 ">
				<OrdexLogo />
				
				<div className="flex flex-col items-end">
					<DigitalClock className="text-2xl font-mono font-bold tabular-nums"/>
					<p className="text-xs text-muted-foreground">
      					CURRENT TIME
    				</p>
				</div>

		</header>

		<main className="px-4 sm:px-6 md:px-8 lg:px-12 xl:px-32 min-h-screen bg-gray-100 dark:bg-gray-900">
			

			<hr />

			<div className="mt-5 mb-1">
				<h1 className="text-5xl font-bold">
					Kitchen Orders
				</h1>
				<p className="text-sm text-muted-foreground">Review incoming tickets and keep service moving.</p>
			</div>
		
			<OrderTabs />
		</main>
		</>
	);
}

import { Outlet, createBrowserRouter } from "react-router";
import Test from "@/accounts/Test";
import { Profile } from "@/accounts/Profile";

const router = createBrowserRouter([
	{
		path: "/accounts",
		element: <Test />,
		children: [
			{ index: true, element: <>ksjsjsdj</>},
			{ path: "profile", element: <Profile />}
		]
	},
	{
	  path: "/menu",
	  element: <Outlet /> ,

	},

  ]);

export default router;
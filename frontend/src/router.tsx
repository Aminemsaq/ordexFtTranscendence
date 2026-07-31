import { Outlet, createBrowserRouter } from "react-router";

const router = createBrowserRouter([
	{
	  path: "/menu",
	  element: <Outlet /> ,

	},
  ]);

export default router;
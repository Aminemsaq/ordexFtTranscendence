import { Outlet, createBrowserRouter } from "react-router";


const router = createBrowserRouter([
	{
	  path: "/",
	  element: <Outlet />,
	  children: [
		{ index: true, element: <h1>IDK but true</h1> },
		
	  ],
	},
  ]);
  
export default router;
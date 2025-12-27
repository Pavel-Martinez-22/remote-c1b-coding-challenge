import React, { ReactElement } from "react";
import Home from "../pages/Home/Home";
import Games from "../pages/Games/Games";
import HeadToHead from "../pages/HeadToHead/HeadToHead";

export interface IRoute {
  path: string;
  linkTitle: string;
  element: ReactElement;
}

export const routes: Array<IRoute> = [
  {
    path: "/",
    linkTitle: "Home",
    element: <Home path="/" />,
  },
  {
    path: "/games",
    linkTitle: "Games",
    element: <Games path="/games" />,
  },
  {
    path: "/headtohead",
    linkTitle: "Head to Head",
    element: <HeadToHead path="/headtohead" />,
  },
];

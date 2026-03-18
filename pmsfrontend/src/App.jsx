import { useEffect, useState } from "react";
import "./App.css";
import Home from "./pages/Home/Home";
import Navbar from "./pages/Home/Project/Navbar";
import { Route, Routes } from "react-router-dom";
import ProjectDetails from "./pages/projectDetails/ProjectDetails";
import IssueDetails from "./pages/Issue/IssueDetails";
import Subscription from "./pages/subscription/Subscription";
import Auth from "./pages/Auth/Auth";
import { useDispatch, useSelector } from "react-redux";
import { getUser } from "./Ridux/Auth/Action";
import { fetchProjects } from "./Ridux/projects/Action";
import UpgradeSuccess from "./pages/subscription/UpgradeSuccess";
import AcceptInvitation from "./pages/projectDetails/AcceptInvitation";



function App() {
  const dispatch=useDispatch();
  const {auth}=useSelector((store)=>store)
  
  useEffect(()=>{
     dispatch(getUser())
     dispatch(fetchProjects({}))
  },[auth.jwt])

  console.log('hello',auth)

  return (
    <>
     { 
     auth.user ? <div>
        <Navbar />

        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/project/:id" element={<ProjectDetails />} />
          <Route
            path="/project/:projectId/issue/:issueId"
            element={<IssueDetails />}
          />
          <Route path="/upgrade_plan" element={<Subscription />} />
          <Route path="/upgrade_plan/success" element={<UpgradeSuccess />} />
          <Route path="/accept_invitation" element={<AcceptInvitation />} />
        </Routes>
      </div>:
      <Auth/>}
      
    </>
  );
}

export default App;

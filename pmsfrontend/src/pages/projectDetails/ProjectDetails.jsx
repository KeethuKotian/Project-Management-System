import { Avatar, AvatarFallback } from "@/components/ui/avatar";
import { Badge } from "@/components/ui/badge";
import { Button } from "@/components/ui/button";
import {
  Dialog,
  DialogClose,
  DialogContent,
  DialogHeader,
  DialogTrigger,
} from "@/components/ui/dialog";
import { ScrollArea } from "@/components/ui/scroll-area";
import { PlusIcon } from "@radix-ui/react-icons";

import React, { useEffect } from "react";
import InviteUserForm from "./InviteUserForm";
import IsuueList from "../Issue/IsuueList";
import ChatBox from "../Issue/ChatBox";
import { useDispatch, useSelector } from "react-redux";
import { fetchProjectByID } from "@/Ridux/projects/Action";
import { useParams } from "react-router-dom";

const ProjectDetails = () => {
  const { project } = useSelector((store) => store);

  const dispatch = useDispatch();
  const { id } = useParams();

  useEffect(() => {
    dispatch(fetchProjectByID(id));
  },[id]);

  const handleProjectInvitation = () => {};

  return (
    <>
      <div className="mt-5 lg:px-10">
        <div className="lg:flex gap-5 justify-between pb-4">
          <ScrollArea className="h-screen  lg:w-[69%] pr-2">
            <div className="text-gray-500 pb-10 w-full">
              <h1 className="text-lg font-semibold pb-5">
                {project.projectDetails?.name}
              </h1>

              <div className="space-y-5 pb-10 text-sm">
                <p className="w-full md:max-w-lg lg:max-w-xl ">
                {project.projectDetails?.discription}
                </p>

                <div className="flex">
                  <p className="w-36">Project Lead:</p>
                  <p>{project.projectDetails?.owner.fullName}</p>
                </div>

                <div className="flex">
                  <p className="w-36">Members:</p>
                  <div className="flex items-center gap-2">
                    {project.projectDetails?.team.map((item) => (
                      <Avatar key={item.id} className="cursor-pointer ">
                        <AvatarFallback className="text-white ">
                          {item.fullName.toUpperCase()[0]}
                        </AvatarFallback>
                      </Avatar>
                    ))}
                  </div>
                  <Dialog>
                    <DialogTrigger>
                      <DialogClose>
                        <Button
                          size="sm"
                          className="ml-2"
                          variant="outline"
                          onClick={handleProjectInvitation}
                        >
                          <span>invite</span>
                          <PlusIcon className="w-3 h-3" />
                        </Button>
                      </DialogClose>
                    </DialogTrigger>
                    <DialogContent>
                      <DialogHeader>Invite User</DialogHeader>
                      <InviteUserForm />
                    </DialogContent>
                  </Dialog>
                </div>

                <div className="flex">
                  <p className="w-36">Category:</p>
                  <p>{project.projectDetails?.category}</p>
                </div>

                <div className="flex">
                  <p className="w-36">status:</p>
                  <Badge>Kethu</Badge>
                </div>
              </div>

              <section>
                <p className="py-5 border-b text-lg -tracking-wider">Tasks</p>
                <div className="lg:flex md:flex gap-3 justify-between py-5">
                  <IsuueList status="pending" title="Todo List" />
                  <IsuueList status="in_progress" title="In progress" />
                  <IsuueList status="done" title="Done" />
                </div>
              </section>
            </div>
          </ScrollArea>
          <div className="lg:w-[30%] rounded-md sticky right-5 top-10">
            <ChatBox />
          </div>
        </div>
      </div>
    </>
  );
};

export default ProjectDetails;

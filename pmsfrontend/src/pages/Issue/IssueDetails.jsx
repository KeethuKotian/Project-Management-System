import { ScrollArea } from "@/components/ui/scroll-area";
import { Tabs, TabsList, TabsTrigger } from "@/components/ui/tabs";
import { TabsContent } from "@radix-ui/react-tabs";
import React, { useEffect } from "react";
import { useParams } from "react-router-dom";
import CreateCommentForm from "./CreateCommentForm";
import CommentCard from "./CommentCard";
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select";
import { Avatar, AvatarFallback } from "@/components/ui/avatar";
import { Badge } from "@/components/ui/badge";
import { useDispatch, useSelector } from "react-redux";
import { fetchIssueById, updateIsuueStatus } from "@/Ridux/Issue/Action";
import { fetchComment } from "@/Ridux/Comments/Action";

const IssueDetails = () => {
  const { projectId, issueId } = useParams();
  const {issue,comment}=useSelector(store=>store)

  const dispatch=useDispatch();

  useEffect(()=>{
    dispatch( fetchIssueById(issueId))
    dispatch(fetchComment(issueId))
  },[issueId])

  const handleUpdateIsuueStatus=(status) => {
      dispatch(updateIsuueStatus({id:issueId,status}))
     
      console.log(status);
  }
  


  return (
    <div className="px-20 py-8 text-gray-500">
      <div className="flex justify-between border p-10 rounded-lg">
        <ScrollArea className="h-[80vh] w-[60%]">
          <div>
            <h1 className="text-lg font-semibold text-gray-400">
              {issue.issuesDetails?.title}
            </h1>
            <p className="text-gray-500 text-sm mt-3">
            {issue.issuesDetails?.discription}
            </p>
          </div>
          <div className="mt-5">
            <h1 className="pb-3">Activity</h1>
            <Tabs defaultValue="comments" className="w-[400px]">
              <TabsList className="mb-5">
                <TabsTrigger value="all">All</TabsTrigger>
                <TabsTrigger value="comments">Comments</TabsTrigger>
                <TabsTrigger value="history">History</TabsTrigger>
              </TabsList>

              <TabsContent value="all">this is for all</TabsContent>

              <TabsContent value="comments">
                <CreateCommentForm issueId={issueId} />
                <div className="mt-8 space-y-6">
                  {comment.comments.map((item) => (
                    <CommentCard item={item} key={item.id} />
                  ))}
                </div>
              </TabsContent>

              <TabsContent value="history">this is for history</TabsContent>
            </Tabs>
          </div>
        </ScrollArea>

        <div className="w-full lg:w-[30%] space-y-2">
          <Select onValueChange={handleUpdateIsuueStatus}>
            <SelectTrigger className="w-[180px]">
              <SelectValue placeholder="To Do" />
            </SelectTrigger>
            <SelectContent>
              <SelectItem value="pending">To Do</SelectItem>
              <SelectItem value="in_progress">In Progress</SelectItem>
              <SelectItem value="done">Done</SelectItem>
            </SelectContent>
          </Select>

          <div className="border rounded-lg">
              <p className="border-b py-3 px-5">Details</p>
              <div className="p-5">
                <div className="space-y-7">
                   <div className="flex gap-10 items-center">
                    <p className="w-[7rem]">Assignee</p>
                    {issue.issuesDetails?.assignee?.fullName?
                      <div className="flex items-center gap-3">
                            <Avatar className='h-8 w-8 text-xs'>
                                <AvatarFallback className='text-white'>
                                {issue.issuesDetails?.assignee?.fullName.toUpperCase()[0]}
                                </AvatarFallback>
                            </Avatar>
                            <p>{issue.issuesDetails?.assignee?.fullName}</p>
                        </div> :
                        <p>unassigned</p>
                    }
                       
                   </div>
                   
                   <div className="flex gap-10 items-center">
                    <p className="w-[7rem]">Lebels</p>
                        <p>None</p>
                   </div>

                   <div className="flex gap-10 items-center">
                    <p className="w-[7rem]">Status</p>
                    <Badge>{issue.issuesDetails?.status}</Badge>
                   </div>

                   <div className="flex gap-10 items-center">
                    <p className="w-[7rem]">Realese</p>
                        <p>19-04-2024</p>
                   </div>

                   <div className="flex gap-10 items-center">
                    <p className="w-[7rem]">Reporter</p>
                        <div className="flex items-center gap-3">
                            <Avatar className='h-8 w-8 text-xs'>
                                <AvatarFallback className='text-white'>
                                    R
                                </AvatarFallback>
                            </Avatar>
                            <p>Raam</p>
                        </div>
                   </div>

                </div>

              </div>
          </div>

        </div>
      </div>
    </div>
  );
};

export default IssueDetails;

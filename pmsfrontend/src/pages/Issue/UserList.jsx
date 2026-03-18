import { Avatar, AvatarFallback } from '@/components/ui/avatar'
import { assignIssueToUser } from '@/Ridux/Issue/Action';
import React from 'react'
import { useDispatch, useSelector } from 'react-redux';

const UserList = ({issueDetails}) => {
 
    const { project } = useSelector((store) => store);
    const dispatch=useDispatch();

    const handleAssignIssueToUser=(userId) => {
      dispatch(assignIssueToUser({issueId:issueDetails.id,userId}))
    }
    

  return (
    <>
    <div className='space-y-2'>
        <div className='border rounded-md'>
            <p className='py-2 px-3'>{ issueDetails.assignee?.fullName || "Unassigned"}</p>
        </div>

        {project.projectDetails?.team.map((item)=><div  onClick={()=>handleAssignIssueToUser(item.id)} key={item} className='text-white py-2 group hover:bg-gray-300 cursor-pointer flex items-center space-x-4 rounded-md border px-4'>
            <Avatar>
                <AvatarFallback className='text-white'>{item.fullName.toUpperCase()[0]}</AvatarFallback>
            </Avatar>
            <div className='space-y-1'>
                <p className='text-sm text-black leading-none'>{item.fullName}</p>
                <p className='text-sm  leading-none text-muted-foreground'>@{item.fullName.toLowerCase()}</p>
            </div>
        </div>)}

    </div>
    </>
  )
}

export default UserList

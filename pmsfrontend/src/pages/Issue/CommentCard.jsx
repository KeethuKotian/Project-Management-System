import { Avatar, AvatarFallback } from "@/components/ui/avatar";
import { Button } from "@/components/ui/button";
import { deleteComment } from "@/Ridux/Comments/Action";
import { TrashIcon } from "@radix-ui/react-icons";
import React from "react";
import { useDispatch } from "react-redux";

const CommentCard = ({item}) => {


  const dispatch=useDispatch();

  const handleCommentDelete=() => {
    dispatch(deleteComment(item.id))
  }
  

  return (
    <div className="flex justify-between">
      <div className="flex items-center gap-4">
        <Avatar>
          <AvatarFallback className="text-white">{item.user.fullName.toUpperCase()[0]}</AvatarFallback>
        </Avatar>

        <div>
            <p>{item.user.fullName}</p>
            <p>{item.content}</p>
        </div>



      </div>
      <Button onClick={handleCommentDelete} className='rounded-full' variant='ghost' size='icon'><TrashIcon/></Button>
    </div>
  );
};

export default CommentCard;

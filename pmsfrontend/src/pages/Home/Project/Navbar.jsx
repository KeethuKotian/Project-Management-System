import { Button } from '@/components/ui/button'
import { DialogHeader, DialogTrigger } from '@/components/ui/dialog'
import { Dialog, DialogContent } from '@/components/ui/dialog'
import React from 'react'
import CreateProjectForm from './CreateProjectForm'
import { DropdownMenu, DropdownMenuContent, DropdownMenuItem, DropdownMenuTrigger } from '@/components/ui/dropdown-menu'
import { PersonIcon } from '@radix-ui/react-icons'
import { useNavigate } from 'react-router-dom'
import { useDispatch, useSelector } from 'react-redux'
import { store } from '@/Ridux/Store'
import { logout } from '@/Ridux/Auth/Action'


const Navbar = () => {
  
  const dispatch=useDispatch();
  const {auth}=useSelector((store)=>store)
  const navigate=useNavigate();

  const handleLogout=() => {
    dispatch(logout())
  }
  

  return (
    <div className='border-b py-4 px-5 flex items-center justify-between '>
        <div className='flex items-center gap-3'> 
            <p className='cursor-pointer' onClick={()=>navigate('/')}>Project Management</p>
            <Dialog>
              <DialogTrigger>
                <Button variant='ghost'>New Project</Button>
              </DialogTrigger>
              
              <DialogContent>
              <DialogHeader>Create New Project</DialogHeader>
                <CreateProjectForm/>
              </DialogContent>
            </Dialog>

            <Button onClick={()=>navigate("/upgrade_plan")} variant='ghost'>Upgrade</Button>

        </div>
        <div className='flex gap-3 items-center'>
          <DropdownMenu>
            <DropdownMenuTrigger>
              <Button  size='icon' className='rounded-full border-2 border-black'>
                <PersonIcon/>
              </Button>
            </DropdownMenuTrigger>

            <DropdownMenuContent>
              <DropdownMenuItem onClick={handleLogout}>Logout</DropdownMenuItem>
            </DropdownMenuContent>
          </DropdownMenu>
          <p>{auth.user?.fullName}</p>
        </div>
      
    </div>
  )
}

export default Navbar

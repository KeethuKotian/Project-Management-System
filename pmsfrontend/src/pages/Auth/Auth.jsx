import React, { useState } from 'react'
import SignUp from './SignUp';
import Login from './Login';
import { Button } from '@/components/ui/button';


const Auth = () => {
  
    const [active,setActive]=useState(true);

  return (
    <div className='loginCntainer flex items-center justify-center min-h-[100vh]'>
        <div className='box h-[30rem] w-[25rem]  flex items-center justify-center rounded-md shadow-xl'>
            <div className='minContainer login'>
                <div className='loginBox w-full px-10 space-y-5'>
                    {active?<SignUp/>:<Login/>}

                    <div>
                        <span>Already have an account?</span>
                        <Button variant='ghost' onClick={()=>setActive(!active)}>{active?'signin':'signup'}</Button>
                    </div>

                </div>

            </div>
        </div>
      
    </div>
  )
}

export default Auth

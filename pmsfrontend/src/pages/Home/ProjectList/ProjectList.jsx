import { Button } from "@/components/ui/button";
import { Card, CardContent } from "@/components/ui/card";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { RadioGroup, RadioGroupItem } from "@/components/ui/radio-group";
import { ScrollArea } from "@/components/ui/scroll-area";
import {
  MagnifyingGlassIcon,
  MixerHorizontalIcon,
} from "@radix-ui/react-icons";
import React, { useEffect } from "react";
import { useState } from "react";
import Projectcard from "../Project/Projectcard";
import { useDispatch, useSelector } from "react-redux";
import { fetchProjects, searchProjects } from "@/Ridux/projects/Action";

export const tags = [
  "all",
  "react",
  "nextjs",
  "spring boot",
  "mysql",
  "mongodb",
  "angular",
  "python",
  "flask",
  "django",
];

const ProjectList = () => {
  const [keyword, setkeyword] = useState("");
  const dispatch=useDispatch();
  const {project}=useSelector(store=>store);

  

  const handleFilterCategory = (value) => {
    if(value=="all"){
      dispatch(fetchProjects({}))
    }else
    dispatch(fetchProjects({category:value}))
   
  };
 
  const handleFilterTag = (value) => {
    console.log("i am called")
    if(value=="all"){
      dispatch(fetchProjects({}))
    }else
    dispatch(fetchProjects({tag:value}))
   
  };

  const handlesearchChange = (e) => {
    setkeyword(e.target.value);
    dispatch(searchProjects(keyword))
  };

  

  return (
    <>
      <div className="relative px-5 lg:px-0 lg:flex gap-5 justify-center w-[70%]  py-5">
        <section className="filterSection">
          <Card className="p-5 sticky top-10">
            <div className="flex justify-between lg:w-[20rem]">
              <p className="text-xl -tracking-wider">Filters</p>

              <Button varient="ghost" size="icon">
                <MixerHorizontalIcon />
              </Button>
            </div>
            <CardContent className="mt-5">
              <ScrollArea className="space-y-7 h-[70vh]">
                <div>
                  <h1 className="pb-3 text-gray-500 border-b">Category</h1>

                  <div className="pt-5">
                    <RadioGroup
                      className="space-y-3 pt-5"
                      defaultValue="all"
                      onValueChange={(value) =>
                        handleFilterCategory(value)
                      }
                    >
                      <div className="flex items-center gap-2">
                        <RadioGroupItem value="all" id="r1" />
                        <Label htmlFor="r1">All</Label>
                      </div>

                      <div className="flex items-center gap-2">
                        <RadioGroupItem value="fullstack" id="r2" />
                        <Label htmlFor="r2">Fullstack</Label>
                      </div>

                      <div className="flex items-center gap-2">
                        <RadioGroupItem value="frontend" id="r3" />
                        <Label htmlFor="r3">Frontend</Label>
                      </div>

                      <div className="flex items-center gap-2">
                        <RadioGroupItem value="backend" id="r4" />
                        <Label htmlFor="r4">Backend</Label>
                      </div>
                    </RadioGroup>
                  </div>
                </div>

                <div className="pt-9">
                  <h1 className="pb-3 text-gray-500 border-b">Tag</h1>

                  <div className="pt-5">
                    <RadioGroup
                      className="space-y-3 pt-5"
                      defaultValue="all"
                      onValueChange={(value) =>
                        handleFilterTag(value)
                      }
                    >
                      {tags.map((item) => (
                        <div key={item} className="flex items-center gap-2 ">
                          <RadioGroupItem value={item} id={`r1-${item}`} />
                          <Label htmlFor={`r1-${item}`}>{item}</Label>
                        </div>
                      ))}
                    </RadioGroup>
                  </div>
                </div>
              </ScrollArea>
            </CardContent>
          </Card>
        </section>

        <section className="projectListSection w-full lg:w[40rem]">
          <div className="flex gap-2 items-center pb-5 justify-between">
            <div className="relative  p-0 w-full">
              <Input
                onChange={handlesearchChange}
                placeholder="search project"
                className="40% px-9"
              />
              <MagnifyingGlassIcon className="absolute top-3 left-4" />
            </div>
          </div>
          <div>
            <div className="space-y-5 min-h-[74vh]">
              {keyword
                ? project.searchProjects?.map((item,index) => <Projectcard item={item} key={item.id*index}/>)
                : project.projects?.map((item) => (
                    <Projectcard key={item.id} item={item}/>
                  ))}
            </div>
          </div>
        </section>
      </div>
    </>
  );
};

export default ProjectList;

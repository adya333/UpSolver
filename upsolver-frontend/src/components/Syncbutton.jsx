import { useEffect, useState } from "react";
import { FiRefreshCw } from "react-icons/fi";
import { latestSyncStatus } from "../services/api";

export default function Syncbutton({onSync}) {
  const [data, setData] = useState();
 const [format,setFormat] = useState();

  async function latestSyncdata()
     {
      try{
       
        const response = await latestSyncStatus();
        const formattedTime = response?.lastSuccessfullSync
        ? new Date(response.lastSuccessfullSync).toLocaleString()
        : "Never";
        setFormat(formattedTime);

        response.lastSuccessfullSync=formattedTime;
        response.duration = response.duration/1000;
        setData(response);
       
      }
      catch(err)
      {
        
        console.log(err);
      }
     }
  useEffect(() => {
    latestSyncdata();
}, []);
  return (

   <div className="flex items-center gap-4">
  <div className="bg-white border border-gray-200 rounded-xl px-4 py-2 shadow-sm">
    <p className="text-[11px] uppercase tracking-wider text-gray-500 font-semibold">
      Last Sync
    </p>

    <p className="text-sm font-semibold text-gray-800 mt-1">
      {format}
    </p>

    <div className="mt-1 flex items-center gap-2 text-xs text-gray-500">
      <span>⏱</span>
      <span>{data?.duration?.toFixed(1)} sec</span>
    </div>
  </div>

  <button
    className="bg-[#0D530E] hover:bg-[#0A430B] transition-colors duration-200 px-4 py-2 rounded-xl text-[#E1DCC9] font-semibold flex items-center gap-2 shadow-md"
    onClick={async () => {
      await onSync();
      await latestSyncdata();
    }}
  >
    Leetcode
    <FiRefreshCw />
  </button>
</div>
  )
}
/* This should call the createProblem() post endpoint from the backend,
 fetch the unsolved problems from the Leetcode and then save it to the database.
 Here we cannot resuse the same function as the filter, as it simply filters out the 
 problems from the local database. */

const API_BASE_URL = "http://localhost:8080/api/problem";
const sync_url = "http://localhost:8080/api/sync";

// this is the get method that fetchs the problems from the database.
export async function getProblems(filters = {})
{
    const params = new URLSearchParams();
    if(filters.problemName)
        params.append("problemName",filters.problemName);
    if(filters.platform)
        params.append("platform",filters.platform);
    if(filters.difficulty)
        params.append("difficulty", filters.difficulty);
    if(filters.status)
        params.append("status",filters.status);
    if(filters.contest)
        params.append("contest",filters.contest);

    const response = await fetch(`${API_BASE_URL}?${params.toString()}`);
    if(!response.ok)
    {
        throw new Error("Failed to fetch problems");
    }
    const data = await response.json();
    return data;
}

// This is the syncs the database with the Contest unsolved Leetcode
// Basically fetches the uncolved questions for the leetcode contest.

export async function syncLeetcode()
{
    const response = await fetch(API_BASE_URL,{
        method:"POST",
    });

    if(!response.ok)
    {
        throw new Error("Failed to sync Problems");
    }

    const data = await response.json();
    return data;
}

export async function latestSyncStatus()
{
    const response  = await fetch(sync_url,{method:"GET"});

    if(!response.ok)
    {
        throw new Error("Failed to fetch the sync status");
    }
    const data = await response.json();
    return data;
}

/* This is the api call for the patch request */
export async function patchProblem(id, statusChange, notesChange)
{
     const body = {};
     if(statusChange!=null)
     {
        body.status=statusChange;
     }

     if(notesChange!=null)
     {
        body.notes=notesChange;
     }

     try{
        const response = await fetch(`${API_BASE_URL}/${id}`, 
            {method:"PATCH",
                headers:{'Content-Type':'application/json'},
             body:JSON.stringify(body)
            }
        );
        if (!response.ok) {
        throw new Error("Failed to update problem");
}
        const result = await response.json();
        return result;
     }
     catch(err)
     {
        console.log(err);
     }
}
/*This is the api call for deleteProblem wndpoint */
export async function deleteProblem(id)
{
   const response = await fetch(`${API_BASE_URL}/${id}`, 
    {method:"DELETE"}
   );

   if(!response.ok)
   {
    throw new Error("Failed to update problem");
   }
   
}
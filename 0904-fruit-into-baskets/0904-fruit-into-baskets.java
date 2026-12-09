class Solution {
    public int totalFruit(int[] fruits) {
        int n=fruits.length;
        int ans=0;
        int ac=0;
        int bc=0;
        int a=-1;
        int b=-1;
        for (int i=0;i<n;i++){
            if (fruits[i]==a){
                ac++;
            }else if(fruits[i]==b){
                bc++;
            }else{
                if (i-1>=0){
                    if (fruits[i-1]==a){
                        int l=i-1;
                        int fa=0;
                        while(l>=0 && fruits[l]==a){
                            fa++;
                            l--;
                        }
                        ac=fa;
                        b=fruits[i];
                        bc=1;
                    }else{
                        int l=i-1;
                        int fb=0;
                        while(l>=0 && fruits[l]==b){
                            fb++;
                            l--;
                        }
                        bc=fb;
                        a=fruits[i];
                        ac=1;
                    }
                }else{
                    bc=1;
                    b=fruits[i];
                }
            }
            ans=Math.max(ans,ac+bc);
        }
        return ans;
    }
}
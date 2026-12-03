package dsa.dsa1_ca2.utils;

import java.util.Comparator;

/** just for practice w/ diff sorting algos **/
public class Sorter {

    // iterates over list starting at the first element and "selects"
    // the next (e.g., lowest) element for that position
    // from the remainder of the list
    public static void selectionSort(int[] a){
        // no need to sort last element bc it is automatically sorted
        // by process of elimination
        for(int sp=0; sp<a.length-1;sp++){
            int idxOfSmallest = sp;// selection point (sp) could already be
                                   // the index of the smallest remaining element

            // select the smallest element from the remaining (unsorted) part of the list
            for(int i=sp+1;i<a.length;i++){
                if(a[i]<a[idxOfSmallest]) idxOfSmallest=i;
            }

            // if selection point is not already index of smallest element
            // swap values with index of smallest element so it is
            if(idxOfSmallest!=sp){
                int tmp = a[sp];
                a[sp]=a[idxOfSmallest];
                a[idxOfSmallest]=tmp;
            }
        }
    }

    public static <T extends Comparable<T>> void selectionSort(LinkedList<T> a){
        for(int sp=0; sp<a.size()-1;sp++){
            int idxOfSmallest=sp;

            for(int i=sp+1; i<a.size();i++){
                if(a.get(i).compareTo(a.get(sp))<0) idxOfSmallest=i;
            }

            if(idxOfSmallest!=sp) a.swap(idxOfSmallest, sp);
        }
    }

    public static <T extends Comparable<T>> void selectionSort(LinkedList<T> a, Comparator<T> c){
        for(int sp=0; sp<a.size()-1;sp++){
            int idxOfSmallest = sp;

            for(int i=sp+1; i<a.size();i++){
                if(c.compare(a.get(i), a.get(sp))<0) idxOfSmallest=i;
            }

            if(idxOfSmallest!=sp) a.swap(idxOfSmallest, sp);
        }
    }

    // takes each element and inserts it into its sorted position
    // elements at & above insertion point must be shifted up to make room
    // scans backwards through sorted elements (only as far as required)
    // to determine correct position
    public static void insertionSort(int[] a){
        // everything before 'e' is already sorted
        for(int e=1;e<a.length;e++){
            int nextElem = a[e], i; // next element to insert

            // work backwards from e
            for(i=e; i>=1 && a[i-1]>nextElem; i--){
                // shift larger elements up into the adjacent slot
                // until a smaller element is encountered
                // or index 1 is reached (lower bound is 1 since i-1 is used)
                // largest element overwrites a[e]
                a[i]=a[i-1];
            }

            // insert element into identified correct position
            // since copy of existing value has alr been shifted up
            // there is no need to make a temporary variable to prevent data loss
            a[i]=nextElem;
        }
    }

    public static <T extends Comparable<T>> void insertionSort(LinkedList<T> a){
        for(int e=1;e<a.size();e++){
            T nextElem = a.get(e);
            int i;

            for(i=e;i>=1 && a.get(i-1).compareTo(nextElem)>0; i--) a.replace(i, a.get(i-1));

            a.replace(i, nextElem);
        }
    }

    public static <T extends Comparable<T>> void insertionSort(LinkedList<T> a, Comparator<T> c){
        for(int e=1; e<a.size(); e++){
            T nextElem = a.get(e);
            int i;

            for(i=e;i>=1 && c.compare(a.get(i-1), nextElem)>0; i--) a.replace(i, a.get(i-1));

            a.replace(i, nextElem);
        }
    }

    // compares pairs of adjacent elements & swaps them as required
    // uses multiple iterations
    // if no swaps performed in a given pass, list already sorted
    // iterates over progressively smaller list as largest relative value gets "bubbled" to top each pass
    public static void bubbleSort(int[] a){
        // n-1 passes req. for list of length n
        for(int b=1; b<a.length; b++){
            // secondary loop iterates only through unsorted elements
            for(int i=0; i<a.length-b; i++){
                // if adjacent pair is in wrong order, swap them
                // swaps so larger value is towards end of list
                if(a[i]>a[i+1]){
                    int tmp=a[i];
                    a[i]=a[i+1];
                    a[i+1]=tmp;
                }
            }
        }
    }

    public static <T extends Comparable<T>> void bubbleSort(LinkedList<T> a){
        for(int b=1;b<a.size();b++){
            for(int i=0; i<a.size()-b;i++){
                if(a.get(i).compareTo(a.get(i+1))>0) a.swap(i, i+1);
            }
        }
    }

    public static <T extends Comparable<T>> void bubbleSort(LinkedList<T> a, Comparator<T> c){
        
    }

    // variation on insertion sort that allows for the exchange of distant elements
    // first fully sorts elements a delta apart, reduces delta by 1 each iteration
    // creates "delta-sorted" interleaved sublists on each iteration
    // when delta is 1, ends with fully sorted list
    public static void shellSort(int[] a){
        final int[] gaps={5,3,1}; // delta can be calculated or explicitly stated but must decrease in size and end in 1

        for(int g : gaps){
            // essentially the same as insertion sort, using g instead of 1
            for(int e=g; e<a.length;e++){
                int elem=a[e], i;

                for(i=e; i>=g && a[i-g]>elem;i-=g) a[i]=a[i-g];

                a[i]=elem;
            }
        }
    }

    public static <T extends Comparable<T>> void shellSort(LinkedList<T> a){
        final int[] gaps={5,3,1};

        for(int g : gaps){
            for(int e=g; e<a.size();e++){
                T elem=a.get(e);
                int i;

                for(i=e; i>=g && a.get(i-g).compareTo(elem)>0;i-=g) a.replace(i, a.get(i-g));

                a.replace(i, elem);
            }
        }
    }

    // recursive divide and conquer
    // split list into 2 parts around a pivot element
    // reorder elements in list to be in one sublist if smaller and other sublist if greater
    // if equal can go either side but be consistent about choice
    // partitions are recursively sorted using same method until sorted
    public static void quickSort(int[] a, int lowerIndex, int higherIndex){
        int leftIndex = lowerIndex;
        int rightIndex = higherIndex;

        int pivot = a[lowerIndex+(higherIndex-lowerIndex)/2]; // use middle as pivot

        while(leftIndex<=rightIndex){ // until left & right indices "cross over", indicating both partitions have been sorted generally around the pivot element?

            while(a[leftIndex]<pivot) leftIndex++; // move until left index element not < pivot
            while(a[rightIndex]>pivot) rightIndex--; // move until right index elem not > pivot

            // if indices haven't crossed over, swap elements
            // if indices not crossed over, means both elements are on the wrong side & swapping will put them on their correct side
            if(leftIndex<=rightIndex){
                int tmp = a[leftIndex];
                a[leftIndex]=a[rightIndex];
                a[rightIndex]=tmp;

                // move both indices to next position before continuing
                leftIndex++;
                rightIndex--;
            }

            // recursive calls to sort partitions
            if(lowerIndex<rightIndex) quickSort(a, lowerIndex, rightIndex);
            if(leftIndex<higherIndex) quickSort(a, leftIndex, higherIndex);
        }
    }

    public static <T extends Comparable<T>> void quickSort(LinkedList<T> a, int lowerIndex, int higherIndex){
        int leftIndex=lowerIndex;
        int rightIndex=higherIndex;

        T pivot = a.get(lowerIndex+(higherIndex-lowerIndex)/2);

        while(leftIndex<=rightIndex){

            while(a.get(leftIndex).compareTo(pivot)<0) leftIndex++;
            while(a.get(rightIndex).compareTo(pivot)>0) rightIndex++;

            if(leftIndex<= rightIndex){
                a.swap(leftIndex, rightIndex);
                leftIndex++;
                rightIndex++;
            }

            if(lowerIndex<rightIndex) quickSort(a, lowerIndex, rightIndex);
            if(leftIndex<higherIndex) quickSort(a, leftIndex, higherIndex);
        }
    }

    // recursive or iterative divde and conquer technique
    // top down approach
    // if input list is 1 element long, return it (alr sorted)
    // otherwise (recursive step) break list into 2 equal-sized sublists & mergesort them
    // recursive calls will return sorted sublists, to be merged on an item-by-item basis
    public static void mergeSort(int[] a){
        if(a.length>1){ // single element list is already sorted

            // create 2 sublists as evenly sized as possible
            int x=a.length/2, y=a.length-x;
            int[] xa=new int[x];
            int[] ya=new int[y];

            // copy elements into sublists
            int i;
            for(i=0;i<x;i++) xa[i]=a[i];
            for(int j=0;j<y;i++,j++) ya[j]=a[i];

            // recursively merge sort sublists independently
            mergeSort(xa);
            mergeSort(ya);

            // merge the 2 sorted sublists
            i=0;
            int xai=0,yai=0;
            while(xai<xa.length&&yai<ya.length)
                // for each index i of the original array a, if the xai-th positioned element of the xa array
                // is less than the yai-th positioned element of the ya array, the element of a at index i
                // is the xai-th element of the xa array and xai is incremented
                // if the xai-th positioned element of xa is not less than the yai-th positioned element of ya,
                // the element at index i of a takes the value of the element at index yai of the ya array and yai is incremented
                // this continues until one or both of the lists run out of elements
                a[i++]=(xa[xai]<ya[yai]) ? xa[xai++] : ya[yai++]; // uses post-incrementation

            // iterate over any remaining elements of the sublists
            // (only one sublist will have remaining elements,
            // and only one element, and it is already sorted as the largest)
            while(xai<xa.length) a[i++]=xa[xai++];
            while(yai<ya.length) a[i++]=ya[yai++];
        }
    }

    public static <T extends Comparable<T>> void mergeSort(LinkedList<T> a){
        if(a.size()>1){
            int x=a.size()/2, y=a.size()-x;
            LinkedList<T> xa = new LinkedList<T>();
            LinkedList<T> ya = new LinkedList<T>();

            int i;
            for(i=0;i<x;i++) xa.add(a.get(i));
            for(int j=0; j<y; i++,j++) ya.add(a.get(i));

            mergeSort(xa);
            mergeSort(ya);

            i=0;

            int xai=0, yai=0;
            while(xai<xa.size()&&yai<ya.size()){
                T tmp = xa.get(xai).compareTo(ya.get(yai))<0 ? xa.get(xai++) : ya.get(yai++);
                a.replace(i++, tmp);
            }

            while(xai<xa.size()) a.replace(i++, xa.get(xai++));
            while(yai<ya.size()) a.replace(i++, ya.get(yai++));
        }
    }
}

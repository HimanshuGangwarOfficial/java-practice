package dev.himanshu.designpatterns.behavioral.iterator;

import java.util.List;

public class PatternIteratorImpl implements PatternIterator{

    List<DesignPattern> patternList;
    int position = 0;

    public PatternIteratorImpl(List<DesignPattern> patternList) {
        this.patternList = patternList;
    }

    @Override
    public DesignPattern next() {
        return patternList.get(position++);
    }

    @Override
    public boolean hasNext() {
        return position<patternList.size()-1;
    }

}

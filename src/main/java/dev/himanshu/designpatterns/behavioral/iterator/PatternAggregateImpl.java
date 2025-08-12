package dev.himanshu.designpatterns.behavioral.iterator;

import java.util.List;

public class PatternAggregateImpl implements PatternAggregate{

    List<DesignPattern> patternList;

    public PatternAggregateImpl(List<DesignPattern> patternList) {
        this.patternList = patternList;
    }

    @Override
    public void addPattern(DesignPattern designPattern) {
        patternList.add(designPattern);
    }

    @Override
    public void removePattern(DesignPattern designPattern) {
        patternList.remove(designPattern);
    }

    @Override
    public PatternIterator getPatternIterator() {
        return new PatternIteratorImpl(patternList);
    }
}

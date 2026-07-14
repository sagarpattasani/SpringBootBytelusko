package com.sagar.BatchProcessingApp.config;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

import com.sagar.BatchProcessingApp.model.Costumer;
/*
 * CostumerProcesser implements the ItemProcessor interface and is used to apply business logic to each
 *  Costumer object before it is written. It can validate, transform, or filter data. In the current 
 *  implementation, it simply returns the same object without any modifications.
 */
public class CostumerProcesser implements ItemProcessor<Costumer, Costumer> {

	@Override
	public @Nullable Costumer process(Costumer item) throws Exception {
		// TODO Auto-generated method stub
		return item;
	}
	

}

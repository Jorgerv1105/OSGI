package com.example.osgi.provider; 
import com.example.osgi.service.MathService; 
import org.osgi.service.component.annotations.Component; 
@Component(service = MathService.class, immediate = true) 
public class MathServiceImpl implements MathService { 
public double add(double a,double b){return a+b;} 
public double sub(double a,double b){return a-b;} 
public double mul(double a,double b){return a*b;} 
public double div(double a,double b){return a/b;} 
} 

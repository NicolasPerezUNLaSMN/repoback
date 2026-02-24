package com.unla.Fitba.helpers;

public class FunctionsHelper {
	public static double ConverterWindDirectionStringToDegrees(String windDirection)
	{	
		double windDirectionDegrees;
		if(windDirection == null)
		{
			windDirection = "";
		}
		switch(windDirection.toUpperCase())
		{
		case "N":
			windDirectionDegrees = 0;
			break;
		case "NNE":
			windDirectionDegrees = 22.50;
			break;
		case "NE":
			windDirectionDegrees = 45;
			break;
		case "ENE":
			windDirectionDegrees = 67.50;
			break;
		case "E":
			windDirectionDegrees = 90;
			break;			
		case "ESE":
			windDirectionDegrees = 112.50;
			break;
		case "SE":
			windDirectionDegrees = 135;
			break;		
		case "SSE":
			windDirectionDegrees = 157.50;
			break;				
		case "S":
			windDirectionDegrees = 180;
			break;
		case "SSO":
			windDirectionDegrees = 202.50;
			break;
		case "SO":
			windDirectionDegrees = 225;
			break;
		case "OSO":
			windDirectionDegrees = 247.50;
			break;	
		case "O":
			windDirectionDegrees = 270;
			break;
		case "ONO":
			windDirectionDegrees = 292.50;
			break;
		case "NO":
			windDirectionDegrees = 315;
			break;
		case "NNO":
			windDirectionDegrees = 337.50;
			break;				
		default: 
			windDirectionDegrees = -1;
		}
		
		return windDirectionDegrees;
	}
}
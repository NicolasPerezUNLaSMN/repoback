package com.unla.Fitba.services;

import com.unla.Fitba.dtos.HistoryDTO;

public interface IHistoryService {
	public HistoryDTO findHistoryByIdStationAndYear(int idStation, int year);
}

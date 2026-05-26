package com.teamzemo.bfhl_surendra.service;

import com.teamzemo.bfhl_surendra.dto.BfhlRequest;
import com.teamzemo.bfhl_surendra.dto.BfhlResponse;

public interface BfhlService {

    BfhlResponse process(BfhlRequest request);
}

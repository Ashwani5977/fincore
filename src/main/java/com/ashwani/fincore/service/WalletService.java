package com.ashwani.fincore.service;

import com.ashwani.fincore.dto.request.WalletRequestDto;
import com.ashwani.fincore.dto.response.WalletResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface WalletService {
    WalletResponseDto createWallet (WalletRequestDto requestDto);
    WalletResponseDto getWalletById (Long walletId);
    List<WalletResponseDto> getWalletsByUserId (Long userId);
    BigDecimal checkBalance (Long walletId);
    WalletResponseDto freezeWallet (Long walletId);
    WalletResponseDto activateWallet (Long walletId);
    WalletResponseDto closeWallet (Long walletId);
}

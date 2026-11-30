package com.ashwani.fincore.service.impl;

import com.ashwani.fincore.dto.request.WalletRequestDto;
import com.ashwani.fincore.dto.response.WalletResponseDto;
import com.ashwani.fincore.entity.User;
import com.ashwani.fincore.entity.Wallet;
import com.ashwani.fincore.enums.WalletStatus;
import com.ashwani.fincore.exception.UserNotFoundException;
import com.ashwani.fincore.exception.WalletNotFoundException;
import com.ashwani.fincore.repository.UserRepository;
import com.ashwani.fincore.repository.WalletRepository;
import com.ashwani.fincore.service.WalletService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class WalletServiceImpl implements WalletService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;

    public WalletServiceImpl(UserRepository userRepository, WalletRepository walletRepository) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
    }

    @Override
    public WalletResponseDto createWallet(WalletRequestDto requestDto) {
        User user = userRepository.findById(requestDto.getUserId()).orElseThrow(
                () -> new UserNotFoundException(
                        "can't create wallet as user not found with id " + requestDto.getUserId()
                )
        );
        Wallet wallet = toWallet(user);
        Wallet savedWallet = walletRepository.save(wallet);
        return toResponseDto (savedWallet);
    }

    @Override
    public WalletResponseDto getWalletById(Long walletId) {
        Wallet wallet = walletRepository.findById(walletId).orElseThrow(
                () -> new WalletNotFoundException(
                        "wallet not found with id " + walletId
                )
        );
        return toResponseDto(wallet);
    }

    @Override
    public List<WalletResponseDto> getWalletsByUserId(Long userId) {
        boolean exists = checkIfUserExists(userId);
        if (!exists) {
            throw new UserNotFoundException(
                    "can't show wallets as user with id " + userId + " donnot exist"
            );
        }
        List<Wallet> walletList = walletRepository.findByUser_UserId(userId);
        return walletList.
                stream().
                map(this::toResponseDto).
                toList();
    }

    @Override
    public BigDecimal checkBalance(Long walletId) {
        Wallet wallet = walletRepository.findById(walletId).orElseThrow(
                () -> new WalletNotFoundException(
                        "wallet not found with id " + walletId
                )
        );
        return wallet.getBalance();
    }

    @Override
    public WalletResponseDto freezeWallet(Long walletId) {
        Wallet wallet = walletRepository.findById(walletId).orElseThrow(
                () -> new WalletNotFoundException(
                        "wallet not found with id " + walletId
                )
        );
        if (wallet.getWalletStatus() == WalletStatus.CLOSED) {
            throw new IllegalStateException(
                    "Wallet cannot be frozen as its already closed"
            );
        }
        wallet.setWalletStatus(WalletStatus.FROZEN);
        Wallet updated = walletRepository.save(wallet);
        return toResponseDto(updated);
    }

    @Override
    public WalletResponseDto activateWallet(Long walletId) {
        Wallet wallet = walletRepository.findById(walletId).orElseThrow(
                () -> new WalletNotFoundException(
                        "wallet not found with id " + walletId
                )
        );
        if (wallet.getWalletStatus() == WalletStatus.CLOSED) {
            throw new IllegalStateException(
                    "Wallet cannot be activated as its already closed"
            );
        }
        wallet.setWalletStatus(WalletStatus.ACTIVE);
        Wallet updated = walletRepository.save(wallet);
        return toResponseDto(updated);
    }

    @Override
    public WalletResponseDto closeWallet(Long walletId) {
        Wallet wallet = walletRepository.findById(walletId).orElseThrow(
                () -> new WalletNotFoundException(
                        "wallet not found with id " + walletId
                )
        );
        BigDecimal balance = wallet.getBalance();
        if (balance.compareTo(BigDecimal.ZERO) != 0) {
            throw new IllegalStateException(
                    "Wallet cannot be closed because balance is not zero"
            );
        }
        if (wallet.getWalletStatus() == WalletStatus.CLOSED) {
            throw new IllegalStateException(
                    "Wallet is already closed"
            );
        }
        wallet.setWalletStatus(WalletStatus.CLOSED);
        Wallet updated = walletRepository.save(wallet);
        return toResponseDto(updated);
    }
    private Wallet toWallet (User user) {
        return new Wallet(user,
                BigDecimal.ZERO,
                WalletStatus.ACTIVE,
                LocalDateTime.now()
        );
    }
    private WalletResponseDto toResponseDto (Wallet wallet) {
        return new WalletResponseDto(
                wallet.getWalletId(),
                wallet.getUser().getUserId(),
                wallet.getBalance(),
                wallet.getWalletStatus(),
                wallet.getCreatedAt()
        );
    }
    private boolean checkIfUserExists (Long userId) {
        Optional<User> byId = userRepository.findById(userId);
        return byId.isPresent();
    }
}

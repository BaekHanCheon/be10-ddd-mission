package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.out.CartRepository;
import com.back.boundedContext.market.out.MarketMemberRepository;
import com.back.global.global.rsData.RsData;
import com.back.shared.cash.dto.CashMemberDto;
import com.back.shared.market.dto.MarketMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MarketCreateCartUseCase {

  private final CartRepository cartRepository;
  private final MarketMemberRepository marketMemberRepository;

  public RsData<Cart> createCart(MarketMemberDto buyer) {
    MarketMember _buyer = marketMemberRepository.getReferenceById(buyer.getId());
    Cart cart = new Cart(_buyer);
    cartRepository.save(cart);

    return new RsData<>(
        "201-1",
        "장바구니가 생성되었습니다.",
        cart
    );
  }
}

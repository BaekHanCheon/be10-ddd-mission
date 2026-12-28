package com.back.boundedContext.cash.in;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

import com.back.boundedContext.cash.app.facade.CashFacade;
import com.back.boundedContext.cash.app.useCase.CashSyncMemberUseCase;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.shared.cash.event.CashMemberCreatedEvent;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import com.back.shared.member.event.MemberJoinedEvent;
import com.back.shared.member.event.MemberModifiedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class CashEventListener {

  private final CashFacade cashFacade;

  @TransactionalEventListener(phase = AFTER_COMMIT)
  @Transactional(propagation = REQUIRES_NEW)
  public void handle(MemberJoinedEvent event) {

    cashFacade.syncMember(event.getMember());
  }// 캐시 멤버 회원가입 이벤트

  @TransactionalEventListener(phase = AFTER_COMMIT)
  @Transactional(propagation = REQUIRES_NEW)
  public void handle(MemberModifiedEvent event) {

    cashFacade.syncMember(event.getMember());
  }// 캐시 멤버 갱신 이벤트

  @TransactionalEventListener(phase = AFTER_COMMIT)
  @Transactional(propagation = REQUIRES_NEW)
  public void handle(CashMemberCreatedEvent event) {

    cashFacade.createWallet(event.getMember());
  }// 캐시 지갑 생성 이벤트

  @TransactionalEventListener(phase = AFTER_COMMIT)
  @Transactional(propagation = REQUIRES_NEW)
  public void handle(MarketOrderPaymentRequestedEvent event) {
    cashFacade.completeOrderPayment(event.getOrder(), event.getPgPaymentAmount());
  }
}

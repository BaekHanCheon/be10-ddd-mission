package com.back.boundedContext.market.domain;

import com.back.global.jpa.entity.BaseManualIdAndTime;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "MARKET_CART")
@NoArgsConstructor
@Getter
public class Cart extends BaseManualIdAndTime{
  @OneToOne(fetch = FetchType.LAZY)
  private MarketMember buyer;

  @OneToMany(mappedBy = "cart", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true)
  private List<CartItem> items = new ArrayList<>();

  private int itemsCount;

  public Cart(MarketMember buyer) {
    super(buyer.getId());
    this.buyer = buyer;
  }

  public boolean hasItems() {
    return itemsCount > 0;
  }

  public void addItem(Product product) {
    CartItem cartItem = new CartItem(this, product);
    this.getItems().add(cartItem);
    this.itemsCount++;
  }

  public void clearItems() {
    items.clear();
    itemsCount = 0;
  }
}

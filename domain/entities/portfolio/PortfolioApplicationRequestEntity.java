package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioApplicationRequestEntity.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003J^\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0005\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0007\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationRequestEntity;", "", "portfolioName", "", "product", ProductIntroRoute.ProductIntroName.IS_TRANSFER, "", ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "initialOrderTarget", "initialTargetType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;", "initialOrderType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;)V", "getPortfolioName", "()Ljava/lang/String;", "getProduct", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInitialOrderTarget", "getInitialTargetType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;", "getInitialOrderType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;)Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationRequestEntity;", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioApplicationRequestEntity {
    private final String initialOrderTarget;
    private final PortfolioApplicationEntity.OrderType initialOrderType;
    private final PortfolioApplicationEntity.TargetType initialTargetType;
    private final Boolean isFindCheckTransfer;
    private final Boolean isTransfer;
    private final String portfolioName;
    private final String product;

    public static /* synthetic */ PortfolioApplicationRequestEntity copy$default(PortfolioApplicationRequestEntity portfolioApplicationRequestEntity, String str, String str2, Boolean bool, Boolean bool2, String str3, PortfolioApplicationEntity.TargetType targetType, PortfolioApplicationEntity.OrderType orderType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioApplicationRequestEntity.portfolioName;
        }
        if ((i & 2) != 0) {
            str2 = portfolioApplicationRequestEntity.product;
        }
        if ((i & 4) != 0) {
            bool = portfolioApplicationRequestEntity.isTransfer;
        }
        if ((i & 8) != 0) {
            bool2 = portfolioApplicationRequestEntity.isFindCheckTransfer;
        }
        if ((i & 16) != 0) {
            str3 = portfolioApplicationRequestEntity.initialOrderTarget;
        }
        if ((i & 32) != 0) {
            targetType = portfolioApplicationRequestEntity.initialTargetType;
        }
        if ((i & 64) != 0) {
            orderType = portfolioApplicationRequestEntity.initialOrderType;
        }
        PortfolioApplicationEntity.TargetType targetType2 = targetType;
        PortfolioApplicationEntity.OrderType orderType2 = orderType;
        String str4 = str3;
        Boolean bool3 = bool;
        return portfolioApplicationRequestEntity.copy(str, str2, bool3, bool2, str4, targetType2, orderType2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioName() {
        return this.portfolioName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getIsTransfer() {
        return this.isTransfer;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getIsFindCheckTransfer() {
        return this.isFindCheckTransfer;
    }

    /* renamed from: component5, reason: from getter */
    public final String getInitialOrderTarget() {
        return this.initialOrderTarget;
    }

    /* renamed from: component6, reason: from getter */
    public final PortfolioApplicationEntity.TargetType getInitialTargetType() {
        return this.initialTargetType;
    }

    /* renamed from: component7, reason: from getter */
    public final PortfolioApplicationEntity.OrderType getInitialOrderType() {
        return this.initialOrderType;
    }

    public final PortfolioApplicationRequestEntity copy(String portfolioName, String product, Boolean isTransfer, Boolean isFindCheckTransfer, String initialOrderTarget, PortfolioApplicationEntity.TargetType initialTargetType, PortfolioApplicationEntity.OrderType initialOrderType) {
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(product, "product");
        return new PortfolioApplicationRequestEntity(portfolioName, product, isTransfer, isFindCheckTransfer, initialOrderTarget, initialTargetType, initialOrderType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioApplicationRequestEntity)) {
            return false;
        }
        PortfolioApplicationRequestEntity portfolioApplicationRequestEntity = (PortfolioApplicationRequestEntity) other;
        return Intrinsics.areEqual(this.portfolioName, portfolioApplicationRequestEntity.portfolioName) && Intrinsics.areEqual(this.product, portfolioApplicationRequestEntity.product) && Intrinsics.areEqual(this.isTransfer, portfolioApplicationRequestEntity.isTransfer) && Intrinsics.areEqual(this.isFindCheckTransfer, portfolioApplicationRequestEntity.isFindCheckTransfer) && Intrinsics.areEqual(this.initialOrderTarget, portfolioApplicationRequestEntity.initialOrderTarget) && this.initialTargetType == portfolioApplicationRequestEntity.initialTargetType && this.initialOrderType == portfolioApplicationRequestEntity.initialOrderType;
    }

    public int hashCode() {
        int hashCode = ((this.portfolioName.hashCode() * 31) + this.product.hashCode()) * 31;
        Boolean bool = this.isTransfer;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isFindCheckTransfer;
        int hashCode3 = (hashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.initialOrderTarget;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        PortfolioApplicationEntity.TargetType targetType = this.initialTargetType;
        int hashCode5 = (hashCode4 + (targetType == null ? 0 : targetType.hashCode())) * 31;
        PortfolioApplicationEntity.OrderType orderType = this.initialOrderType;
        return hashCode5 + (orderType != null ? orderType.hashCode() : 0);
    }

    public String toString() {
        return "PortfolioApplicationRequestEntity(portfolioName=" + this.portfolioName + ", product=" + this.product + ", isTransfer=" + this.isTransfer + ", isFindCheckTransfer=" + this.isFindCheckTransfer + ", initialOrderTarget=" + this.initialOrderTarget + ", initialTargetType=" + this.initialTargetType + ", initialOrderType=" + this.initialOrderType + ")";
    }

    public PortfolioApplicationRequestEntity(String portfolioName, String product, Boolean bool, Boolean bool2, String str, PortfolioApplicationEntity.TargetType targetType, PortfolioApplicationEntity.OrderType orderType) {
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(product, "product");
        this.portfolioName = portfolioName;
        this.product = product;
        this.isTransfer = bool;
        this.isFindCheckTransfer = bool2;
        this.initialOrderTarget = str;
        this.initialTargetType = targetType;
        this.initialOrderType = orderType;
    }

    public /* synthetic */ PortfolioApplicationRequestEntity(String str, String str2, Boolean bool, Boolean bool2, String str3, PortfolioApplicationEntity.TargetType targetType, PortfolioApplicationEntity.OrderType orderType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : targetType, (i & 64) != 0 ? null : orderType);
    }

    public final String getPortfolioName() {
        return this.portfolioName;
    }

    public final String getProduct() {
        return this.product;
    }

    public final Boolean isTransfer() {
        return this.isTransfer;
    }

    public final Boolean isFindCheckTransfer() {
        return this.isFindCheckTransfer;
    }

    public final String getInitialOrderTarget() {
        return this.initialOrderTarget;
    }

    public final PortfolioApplicationEntity.TargetType getInitialTargetType() {
        return this.initialTargetType;
    }

    public final PortfolioApplicationEntity.OrderType getInitialOrderType() {
        return this.initialOrderType;
    }
}

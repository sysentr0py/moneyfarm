package com.moneyfarm.domain.entities.account;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllowanceEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/account/AllowanceEntity;", "", "taxYearAllowance", "", "remainingAllowance", "taxYear", "", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;I)V", "getTaxYearAllowance", "()Ljava/lang/Number;", "getRemainingAllowance", "getTaxYear", "()I", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class AllowanceEntity {
    private final Number remainingAllowance;
    private final int taxYear;
    private final Number taxYearAllowance;

    public static /* synthetic */ AllowanceEntity copy$default(AllowanceEntity allowanceEntity, Number number, Number number2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            number = allowanceEntity.taxYearAllowance;
        }
        if ((i2 & 2) != 0) {
            number2 = allowanceEntity.remainingAllowance;
        }
        if ((i2 & 4) != 0) {
            i = allowanceEntity.taxYear;
        }
        return allowanceEntity.copy(number, number2, i);
    }

    /* renamed from: component1, reason: from getter */
    public final Number getTaxYearAllowance() {
        return this.taxYearAllowance;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getRemainingAllowance() {
        return this.remainingAllowance;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTaxYear() {
        return this.taxYear;
    }

    public final AllowanceEntity copy(Number taxYearAllowance, Number remainingAllowance, int taxYear) {
        Intrinsics.checkNotNullParameter(taxYearAllowance, "taxYearAllowance");
        Intrinsics.checkNotNullParameter(remainingAllowance, "remainingAllowance");
        return new AllowanceEntity(taxYearAllowance, remainingAllowance, taxYear);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllowanceEntity)) {
            return false;
        }
        AllowanceEntity allowanceEntity = (AllowanceEntity) other;
        return Intrinsics.areEqual(this.taxYearAllowance, allowanceEntity.taxYearAllowance) && Intrinsics.areEqual(this.remainingAllowance, allowanceEntity.remainingAllowance) && this.taxYear == allowanceEntity.taxYear;
    }

    public int hashCode() {
        return (((this.taxYearAllowance.hashCode() * 31) + this.remainingAllowance.hashCode()) * 31) + Integer.hashCode(this.taxYear);
    }

    public String toString() {
        return "AllowanceEntity(taxYearAllowance=" + this.taxYearAllowance + ", remainingAllowance=" + this.remainingAllowance + ", taxYear=" + this.taxYear + ")";
    }

    public AllowanceEntity(Number taxYearAllowance, Number remainingAllowance, int i) {
        Intrinsics.checkNotNullParameter(taxYearAllowance, "taxYearAllowance");
        Intrinsics.checkNotNullParameter(remainingAllowance, "remainingAllowance");
        this.taxYearAllowance = taxYearAllowance;
        this.remainingAllowance = remainingAllowance;
        this.taxYear = i;
    }

    public final Number getRemainingAllowance() {
        return this.remainingAllowance;
    }

    public final int getTaxYear() {
        return this.taxYear;
    }

    public final Number getTaxYearAllowance() {
        return this.taxYearAllowance;
    }
}

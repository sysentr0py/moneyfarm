package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOrderDestinationEntity.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity;", "", "Portfolio", "Account", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity$Account;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity$Portfolio;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PaymentOrderDestinationEntity {

    /* compiled from: PaymentOrderDestinationEntity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity$Portfolio;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity;", "portfolioId", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getPortfolioId", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes9.dex */
    public static final class Portfolio implements PaymentOrderDestinationEntity {
        private final String portfolioId;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Portfolio m11231boximpl(String str) {
            return new Portfolio(str);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static String m11232constructorimpl(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return portfolioId;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m11233equalsimpl(String str, Object obj) {
            return (obj instanceof Portfolio) && Intrinsics.areEqual(str, ((Portfolio) obj).m11237unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m11234equalsimpl0(String str, String str2) {
            return Intrinsics.areEqual(str, str2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m11235hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m11236toStringimpl(String str) {
            return "Portfolio(portfolioId=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m11233equalsimpl(this.portfolioId, obj);
        }

        public int hashCode() {
            return m11235hashCodeimpl(this.portfolioId);
        }

        public String toString() {
            return m11236toStringimpl(this.portfolioId);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m11237unboximpl() {
            return this.portfolioId;
        }

        private /* synthetic */ Portfolio(String str) {
            this.portfolioId = str;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: PaymentOrderDestinationEntity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity$Account;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderDestinationEntity;", "accountId", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getAccountId", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes9.dex */
    public static final class Account implements PaymentOrderDestinationEntity {
        private final String accountId;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Account m11224boximpl(String str) {
            return new Account(str);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static String m11225constructorimpl(String accountId) {
            Intrinsics.checkNotNullParameter(accountId, "accountId");
            return accountId;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m11226equalsimpl(String str, Object obj) {
            return (obj instanceof Account) && Intrinsics.areEqual(str, ((Account) obj).m11230unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m11227equalsimpl0(String str, String str2) {
            return Intrinsics.areEqual(str, str2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m11228hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m11229toStringimpl(String str) {
            return "Account(accountId=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m11226equalsimpl(this.accountId, obj);
        }

        public int hashCode() {
            return m11228hashCodeimpl(this.accountId);
        }

        public String toString() {
            return m11229toStringimpl(this.accountId);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m11230unboximpl() {
            return this.accountId;
        }

        private /* synthetic */ Account(String str) {
            this.accountId = str;
        }

        public final String getAccountId() {
            return this.accountId;
        }
    }
}

package com.moneyfarm.sections.instrument.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailsPageArgs.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;", "Landroid/os/Parcelable;", "<init>", "()V", "instrumentId", "", "getInstrumentId", "()Ljava/lang/String;", "addToRecurringPlan", "", "getAddToRecurringPlan", "()Z", "WithPortfolio", "WithXoProduct", "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs$WithPortfolio;", "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs$WithXoProduct;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class InstrumentDetailsPageArgs implements Parcelable {
    public static final int $stable = 0;

    public /* synthetic */ InstrumentDetailsPageArgs(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean getAddToRecurringPlan();

    public abstract String getInstrumentId();

    private InstrumentDetailsPageArgs() {
    }

    /* compiled from: InstrumentDetailsPageArgs.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs$WithPortfolio;", "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;", "instrumentId", "", "portfolioId", "addToRecurringPlan", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getInstrumentId", "()Ljava/lang/String;", "getPortfolioId", "getAddToRecurringPlan", "()Z", "component1", "component2", "component3", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class WithPortfolio extends InstrumentDetailsPageArgs {
        public static final int $stable = 0;
        public static final Parcelable.Creator<WithPortfolio> CREATOR = new Creator();
        private final boolean addToRecurringPlan;
        private final String instrumentId;
        private final String portfolioId;

        /* compiled from: InstrumentDetailsPageArgs.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<WithPortfolio> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WithPortfolio createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new WithPortfolio(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WithPortfolio[] newArray(int i) {
                return new WithPortfolio[i];
            }
        }

        public static /* synthetic */ WithPortfolio copy$default(WithPortfolio withPortfolio, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = withPortfolio.instrumentId;
            }
            if ((i & 2) != 0) {
                str2 = withPortfolio.portfolioId;
            }
            if ((i & 4) != 0) {
                z = withPortfolio.addToRecurringPlan;
            }
            return withPortfolio.copy(str, str2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getAddToRecurringPlan() {
            return this.addToRecurringPlan;
        }

        public final WithPortfolio copy(String instrumentId, String portfolioId, boolean addToRecurringPlan) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new WithPortfolio(instrumentId, portfolioId, addToRecurringPlan);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WithPortfolio)) {
                return false;
            }
            WithPortfolio withPortfolio = (WithPortfolio) other;
            return Intrinsics.areEqual(this.instrumentId, withPortfolio.instrumentId) && Intrinsics.areEqual(this.portfolioId, withPortfolio.portfolioId) && this.addToRecurringPlan == withPortfolio.addToRecurringPlan;
        }

        public int hashCode() {
            return (((this.instrumentId.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + Boolean.hashCode(this.addToRecurringPlan);
        }

        public String toString() {
            return "WithPortfolio(instrumentId=" + this.instrumentId + ", portfolioId=" + this.portfolioId + ", addToRecurringPlan=" + this.addToRecurringPlan + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.instrumentId);
            dest.writeString(this.portfolioId);
            dest.writeInt(this.addToRecurringPlan ? 1 : 0);
        }

        public /* synthetic */ WithPortfolio(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z);
        }

        @Override // com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs
        public String getInstrumentId() {
            return this.instrumentId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        @Override // com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs
        public boolean getAddToRecurringPlan() {
            return this.addToRecurringPlan;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithPortfolio(String instrumentId, String portfolioId, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.instrumentId = instrumentId;
            this.portfolioId = portfolioId;
            this.addToRecurringPlan = z;
        }
    }

    /* compiled from: InstrumentDetailsPageArgs.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs$WithXoProduct;", "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;", "instrumentId", "", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "addToRecurringPlan", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/XOProductEntity;Z)V", "getInstrumentId", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getAddToRecurringPlan", "()Z", "component1", "component2", "component3", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class WithXoProduct extends InstrumentDetailsPageArgs {
        public static final int $stable = 0;
        public static final Parcelable.Creator<WithXoProduct> CREATOR = new Creator();
        private final boolean addToRecurringPlan;
        private final String instrumentId;
        private final XOProductEntity product;

        /* compiled from: InstrumentDetailsPageArgs.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<WithXoProduct> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WithXoProduct createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new WithXoProduct(parcel.readString(), XOProductEntity.valueOf(parcel.readString()), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WithXoProduct[] newArray(int i) {
                return new WithXoProduct[i];
            }
        }

        public static /* synthetic */ WithXoProduct copy$default(WithXoProduct withXoProduct, String str, XOProductEntity xOProductEntity, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = withXoProduct.instrumentId;
            }
            if ((i & 2) != 0) {
                xOProductEntity = withXoProduct.product;
            }
            if ((i & 4) != 0) {
                z = withXoProduct.addToRecurringPlan;
            }
            return withXoProduct.copy(str, xOProductEntity, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component2, reason: from getter */
        public final XOProductEntity getProduct() {
            return this.product;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getAddToRecurringPlan() {
            return this.addToRecurringPlan;
        }

        public final WithXoProduct copy(String instrumentId, XOProductEntity product, boolean addToRecurringPlan) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(product, "product");
            return new WithXoProduct(instrumentId, product, addToRecurringPlan);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WithXoProduct)) {
                return false;
            }
            WithXoProduct withXoProduct = (WithXoProduct) other;
            return Intrinsics.areEqual(this.instrumentId, withXoProduct.instrumentId) && this.product == withXoProduct.product && this.addToRecurringPlan == withXoProduct.addToRecurringPlan;
        }

        public int hashCode() {
            return (((this.instrumentId.hashCode() * 31) + this.product.hashCode()) * 31) + Boolean.hashCode(this.addToRecurringPlan);
        }

        public String toString() {
            return "WithXoProduct(instrumentId=" + this.instrumentId + ", product=" + this.product + ", addToRecurringPlan=" + this.addToRecurringPlan + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.instrumentId);
            dest.writeString(this.product.name());
            dest.writeInt(this.addToRecurringPlan ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithXoProduct(String instrumentId, XOProductEntity product, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(product, "product");
            this.instrumentId = instrumentId;
            this.product = product;
            this.addToRecurringPlan = z;
        }

        public /* synthetic */ WithXoProduct(String str, XOProductEntity xOProductEntity, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, xOProductEntity, (i & 4) != 0 ? false : z);
        }

        @Override // com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs
        public boolean getAddToRecurringPlan() {
            return this.addToRecurringPlan;
        }

        @Override // com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs
        public String getInstrumentId() {
            return this.instrumentId;
        }

        public final XOProductEntity getProduct() {
            return this.product;
        }
    }
}

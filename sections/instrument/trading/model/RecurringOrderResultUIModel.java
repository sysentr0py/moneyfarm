package com.moneyfarm.sections.instrument.trading.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderWithBankAccountEntity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderResultUIModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel;", "Landroid/os/Parcelable;", "<init>", "()V", "Error", "Success", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Error;", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class RecurringOrderResultUIModel implements Parcelable {
    public static final int $stable = 0;

    public /* synthetic */ RecurringOrderResultUIModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RecurringOrderResultUIModel() {
    }

    /* compiled from: RecurringOrderResultUIModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Error;", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error extends RecurringOrderResultUIModel {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();
        public static final Parcelable.Creator<Error> CREATOR = new Creator();

        /* compiled from: RecurringOrderResultUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<Error> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Error createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Error.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Error[] newArray(int i) {
                return new Error[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1572569123;
        }

        public String toString() {
            return "Error";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private Error() {
            super(null);
        }
    }

    /* compiled from: RecurringOrderResultUIModel.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001+B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020 HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success;", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel;", "instrumentName", "", "orderTotalCost", "", "recurringPlanTotalCost", "Ljava/math/BigDecimal;", "isFirstOrderInPortfolio", "", "mainCtaAction", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;", "isUpdateOrder", "<init>", "(Ljava/lang/String;DLjava/math/BigDecimal;ZLcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;Z)V", "getInstrumentName", "()Ljava/lang/String;", "getOrderTotalCost", "()D", "getRecurringPlanTotalCost", "()Ljava/math/BigDecimal;", "()Z", "getMainCtaAction", "()Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MainAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Success extends RecurringOrderResultUIModel {
        public static final int $stable = 8;
        public static final Parcelable.Creator<Success> CREATOR = new Creator();
        private final String instrumentName;
        private final boolean isFirstOrderInPortfolio;
        private final boolean isUpdateOrder;
        private final MainAction mainCtaAction;
        private final double orderTotalCost;
        private final BigDecimal recurringPlanTotalCost;

        /* compiled from: RecurringOrderResultUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<Success> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Success createFromParcel(Parcel parcel) {
                boolean z;
                boolean z2;
                MainAction mainAction;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String readString = parcel.readString();
                double readDouble = parcel.readDouble();
                BigDecimal bigDecimal = (BigDecimal) parcel.readSerializable();
                boolean z3 = true;
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = true;
                    z3 = false;
                }
                MainAction mainAction2 = (MainAction) parcel.readParcelable(Success.class.getClassLoader());
                if (parcel.readInt() != 0) {
                    mainAction = mainAction2;
                    z2 = z;
                } else {
                    z2 = false;
                    mainAction = mainAction2;
                }
                return new Success(readString, readDouble, bigDecimal, z3, mainAction, z2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Success[] newArray(int i) {
                return new Success[i];
            }
        }

        public static /* synthetic */ Success copy$default(Success success, String str, double d, BigDecimal bigDecimal, boolean z, MainAction mainAction, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = success.instrumentName;
            }
            if ((i & 2) != 0) {
                d = success.orderTotalCost;
            }
            if ((i & 4) != 0) {
                bigDecimal = success.recurringPlanTotalCost;
            }
            if ((i & 8) != 0) {
                z = success.isFirstOrderInPortfolio;
            }
            if ((i & 16) != 0) {
                mainAction = success.mainCtaAction;
            }
            if ((i & 32) != 0) {
                z2 = success.isUpdateOrder;
            }
            return success.copy(str, d, bigDecimal, z, mainAction, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentName() {
            return this.instrumentName;
        }

        /* renamed from: component2, reason: from getter */
        public final double getOrderTotalCost() {
            return this.orderTotalCost;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getRecurringPlanTotalCost() {
            return this.recurringPlanTotalCost;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getIsFirstOrderInPortfolio() {
            return this.isFirstOrderInPortfolio;
        }

        /* renamed from: component5, reason: from getter */
        public final MainAction getMainCtaAction() {
            return this.mainCtaAction;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getIsUpdateOrder() {
            return this.isUpdateOrder;
        }

        public final Success copy(String instrumentName, double orderTotalCost, BigDecimal recurringPlanTotalCost, boolean isFirstOrderInPortfolio, MainAction mainCtaAction, boolean isUpdateOrder) {
            Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
            Intrinsics.checkNotNullParameter(recurringPlanTotalCost, "recurringPlanTotalCost");
            Intrinsics.checkNotNullParameter(mainCtaAction, "mainCtaAction");
            return new Success(instrumentName, orderTotalCost, recurringPlanTotalCost, isFirstOrderInPortfolio, mainCtaAction, isUpdateOrder);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.instrumentName, success.instrumentName) && Double.compare(this.orderTotalCost, success.orderTotalCost) == 0 && Intrinsics.areEqual(this.recurringPlanTotalCost, success.recurringPlanTotalCost) && this.isFirstOrderInPortfolio == success.isFirstOrderInPortfolio && Intrinsics.areEqual(this.mainCtaAction, success.mainCtaAction) && this.isUpdateOrder == success.isUpdateOrder;
        }

        public int hashCode() {
            return (((((((((this.instrumentName.hashCode() * 31) + Double.hashCode(this.orderTotalCost)) * 31) + this.recurringPlanTotalCost.hashCode()) * 31) + Boolean.hashCode(this.isFirstOrderInPortfolio)) * 31) + this.mainCtaAction.hashCode()) * 31) + Boolean.hashCode(this.isUpdateOrder);
        }

        public String toString() {
            return "Success(instrumentName=" + this.instrumentName + ", orderTotalCost=" + this.orderTotalCost + ", recurringPlanTotalCost=" + this.recurringPlanTotalCost + ", isFirstOrderInPortfolio=" + this.isFirstOrderInPortfolio + ", mainCtaAction=" + this.mainCtaAction + ", isUpdateOrder=" + this.isUpdateOrder + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.instrumentName);
            dest.writeDouble(this.orderTotalCost);
            dest.writeSerializable(this.recurringPlanTotalCost);
            dest.writeInt(this.isFirstOrderInPortfolio ? 1 : 0);
            dest.writeParcelable(this.mainCtaAction, flags);
            dest.writeInt(this.isUpdateOrder ? 1 : 0);
        }

        public final String getInstrumentName() {
            return this.instrumentName;
        }

        public final double getOrderTotalCost() {
            return this.orderTotalCost;
        }

        public final BigDecimal getRecurringPlanTotalCost() {
            return this.recurringPlanTotalCost;
        }

        public final boolean isFirstOrderInPortfolio() {
            return this.isFirstOrderInPortfolio;
        }

        public final MainAction getMainCtaAction() {
            return this.mainCtaAction;
        }

        public final boolean isUpdateOrder() {
            return this.isUpdateOrder;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String instrumentName, double d, BigDecimal recurringPlanTotalCost, boolean z, MainAction mainCtaAction, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
            Intrinsics.checkNotNullParameter(recurringPlanTotalCost, "recurringPlanTotalCost");
            Intrinsics.checkNotNullParameter(mainCtaAction, "mainCtaAction");
            this.instrumentName = instrumentName;
            this.orderTotalCost = d;
            this.recurringPlanTotalCost = recurringPlanTotalCost;
            this.isFirstOrderInPortfolio = z;
            this.mainCtaAction = mainCtaAction;
            this.isUpdateOrder = z2;
        }

        /* compiled from: RecurringOrderResultUIModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;", "Landroid/os/Parcelable;", "<init>", "()V", "GoToPortfolio", "SetupRecurringPayment", "InsufficientRecurringPaymentAmount", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction$GoToPortfolio;", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction$InsufficientRecurringPaymentAmount;", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction$SetupRecurringPayment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static abstract class MainAction implements Parcelable {
            public static final int $stable = 0;

            public /* synthetic */ MainAction(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private MainAction() {
            }

            /* compiled from: RecurringOrderResultUIModel.kt */
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction$GoToPortfolio;", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class GoToPortfolio extends MainAction {
                public static final int $stable = 0;
                public static final GoToPortfolio INSTANCE = new GoToPortfolio();
                public static final Parcelable.Creator<GoToPortfolio> CREATOR = new Creator();

                /* compiled from: RecurringOrderResultUIModel.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final class Creator implements Parcelable.Creator<GoToPortfolio> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final GoToPortfolio createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        parcel.readInt();
                        return GoToPortfolio.INSTANCE;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final GoToPortfolio[] newArray(int i) {
                        return new GoToPortfolio[i];
                    }
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof GoToPortfolio)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 634203446;
                }

                public String toString() {
                    return "GoToPortfolio";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeInt(1);
                }

                private GoToPortfolio() {
                    super(null);
                }
            }

            /* compiled from: RecurringOrderResultUIModel.kt */
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction$SetupRecurringPayment;", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;", "recurringPlanDay", "", "<init>", "(I)V", "getRecurringPlanDay", "()I", "component1", "copy", "describeContents", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class SetupRecurringPayment extends MainAction {
                public static final int $stable = 0;
                public static final Parcelable.Creator<SetupRecurringPayment> CREATOR = new Creator();
                private final int recurringPlanDay;

                /* compiled from: RecurringOrderResultUIModel.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final class Creator implements Parcelable.Creator<SetupRecurringPayment> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final SetupRecurringPayment createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new SetupRecurringPayment(parcel.readInt());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final SetupRecurringPayment[] newArray(int i) {
                        return new SetupRecurringPayment[i];
                    }
                }

                public static /* synthetic */ SetupRecurringPayment copy$default(SetupRecurringPayment setupRecurringPayment, int i, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = setupRecurringPayment.recurringPlanDay;
                    }
                    return setupRecurringPayment.copy(i);
                }

                /* renamed from: component1, reason: from getter */
                public final int getRecurringPlanDay() {
                    return this.recurringPlanDay;
                }

                public final SetupRecurringPayment copy(int recurringPlanDay) {
                    return new SetupRecurringPayment(recurringPlanDay);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof SetupRecurringPayment) && this.recurringPlanDay == ((SetupRecurringPayment) other).recurringPlanDay;
                }

                public int hashCode() {
                    return Integer.hashCode(this.recurringPlanDay);
                }

                public String toString() {
                    return "SetupRecurringPayment(recurringPlanDay=" + this.recurringPlanDay + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeInt(this.recurringPlanDay);
                }

                public SetupRecurringPayment(int i) {
                    super(null);
                    this.recurringPlanDay = i;
                }

                public final int getRecurringPlanDay() {
                    return this.recurringPlanDay;
                }
            }

            /* compiled from: RecurringOrderResultUIModel.kt */
            @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction$InsufficientRecurringPaymentAmount;", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;", "investmentOrders", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;", "paymentOrdersWithBankInfo", "", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderWithBankAccountEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;Ljava/util/List;)V", "getInvestmentOrders", "()Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;", "getPaymentOrdersWithBankInfo", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class InsufficientRecurringPaymentAmount extends MainAction {
                public static final int $stable = 8;
                public static final Parcelable.Creator<InsufficientRecurringPaymentAmount> CREATOR = new Creator();
                private final InvestmentOrdersEntity investmentOrders;
                private final List<PaymentOrderWithBankAccountEntity> paymentOrdersWithBankInfo;

                /* compiled from: RecurringOrderResultUIModel.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final class Creator implements Parcelable.Creator<InsufficientRecurringPaymentAmount> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final InsufficientRecurringPaymentAmount createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        InvestmentOrdersEntity investmentOrdersEntity = (InvestmentOrdersEntity) parcel.readParcelable(InsufficientRecurringPaymentAmount.class.getClassLoader());
                        int readInt = parcel.readInt();
                        ArrayList arrayList = new ArrayList(readInt);
                        for (int i = 0; i != readInt; i++) {
                            arrayList.add(parcel.readParcelable(InsufficientRecurringPaymentAmount.class.getClassLoader()));
                        }
                        return new InsufficientRecurringPaymentAmount(investmentOrdersEntity, arrayList);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final InsufficientRecurringPaymentAmount[] newArray(int i) {
                        return new InsufficientRecurringPaymentAmount[i];
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ InsufficientRecurringPaymentAmount copy$default(InsufficientRecurringPaymentAmount insufficientRecurringPaymentAmount, InvestmentOrdersEntity investmentOrdersEntity, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        investmentOrdersEntity = insufficientRecurringPaymentAmount.investmentOrders;
                    }
                    if ((i & 2) != 0) {
                        list = insufficientRecurringPaymentAmount.paymentOrdersWithBankInfo;
                    }
                    return insufficientRecurringPaymentAmount.copy(investmentOrdersEntity, list);
                }

                /* renamed from: component1, reason: from getter */
                public final InvestmentOrdersEntity getInvestmentOrders() {
                    return this.investmentOrders;
                }

                public final List<PaymentOrderWithBankAccountEntity> component2() {
                    return this.paymentOrdersWithBankInfo;
                }

                public final InsufficientRecurringPaymentAmount copy(InvestmentOrdersEntity investmentOrders, List<PaymentOrderWithBankAccountEntity> paymentOrdersWithBankInfo) {
                    Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
                    Intrinsics.checkNotNullParameter(paymentOrdersWithBankInfo, "paymentOrdersWithBankInfo");
                    return new InsufficientRecurringPaymentAmount(investmentOrders, paymentOrdersWithBankInfo);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof InsufficientRecurringPaymentAmount)) {
                        return false;
                    }
                    InsufficientRecurringPaymentAmount insufficientRecurringPaymentAmount = (InsufficientRecurringPaymentAmount) other;
                    return Intrinsics.areEqual(this.investmentOrders, insufficientRecurringPaymentAmount.investmentOrders) && Intrinsics.areEqual(this.paymentOrdersWithBankInfo, insufficientRecurringPaymentAmount.paymentOrdersWithBankInfo);
                }

                public int hashCode() {
                    return (this.investmentOrders.hashCode() * 31) + this.paymentOrdersWithBankInfo.hashCode();
                }

                public String toString() {
                    return "InsufficientRecurringPaymentAmount(investmentOrders=" + this.investmentOrders + ", paymentOrdersWithBankInfo=" + this.paymentOrdersWithBankInfo + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeParcelable(this.investmentOrders, flags);
                    List<PaymentOrderWithBankAccountEntity> list = this.paymentOrdersWithBankInfo;
                    dest.writeInt(list.size());
                    Iterator<PaymentOrderWithBankAccountEntity> it = list.iterator();
                    while (it.hasNext()) {
                        dest.writeParcelable(it.next(), flags);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public InsufficientRecurringPaymentAmount(InvestmentOrdersEntity investmentOrders, List<PaymentOrderWithBankAccountEntity> paymentOrdersWithBankInfo) {
                    super(null);
                    Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
                    Intrinsics.checkNotNullParameter(paymentOrdersWithBankInfo, "paymentOrdersWithBankInfo");
                    this.investmentOrders = investmentOrders;
                    this.paymentOrdersWithBankInfo = paymentOrdersWithBankInfo;
                }

                public final InvestmentOrdersEntity getInvestmentOrders() {
                    return this.investmentOrders;
                }

                public final List<PaymentOrderWithBankAccountEntity> getPaymentOrdersWithBankInfo() {
                    return this.paymentOrdersWithBankInfo;
                }
            }
        }
    }
}

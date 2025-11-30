package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SetupRecurringPaymentScreenState.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001:\u0003-./BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010'\u001a\u00020\u0010HÆ\u0003JW\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010)\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState;", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "recurringPlanDayOrdinal", "", "selectedPaymentDay", "", "sources", "", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source;", "selectedSourceId", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "alert", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Alert;", "showAddBankAccountCta", "", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/lang/String;ILjava/util/List;Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Alert;Z)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getRecurringPlanDayOrdinal", "()Ljava/lang/String;", "getSelectedPaymentDay", "()I", "getSources", "()Ljava/util/List;", "getSelectedSourceId", "()Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "getAlert", "()Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Alert;", "getShowAddBankAccountCta", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "Source", "Alert", "SourceId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class SetupRecurringPaymentScreenState {
    public static final int $stable = 8;
    private final Alert alert;
    private final PlatformEntity platform;
    private final String recurringPlanDayOrdinal;
    private final int selectedPaymentDay;
    private final SourceId selectedSourceId;
    private final boolean showAddBankAccountCta;
    private final List<Source> sources;

    public static /* synthetic */ SetupRecurringPaymentScreenState copy$default(SetupRecurringPaymentScreenState setupRecurringPaymentScreenState, PlatformEntity platformEntity, String str, int i, List list, SourceId sourceId, Alert alert, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            platformEntity = setupRecurringPaymentScreenState.platform;
        }
        if ((i2 & 2) != 0) {
            str = setupRecurringPaymentScreenState.recurringPlanDayOrdinal;
        }
        if ((i2 & 4) != 0) {
            i = setupRecurringPaymentScreenState.selectedPaymentDay;
        }
        if ((i2 & 8) != 0) {
            list = setupRecurringPaymentScreenState.sources;
        }
        if ((i2 & 16) != 0) {
            sourceId = setupRecurringPaymentScreenState.selectedSourceId;
        }
        if ((i2 & 32) != 0) {
            alert = setupRecurringPaymentScreenState.alert;
        }
        if ((i2 & 64) != 0) {
            z = setupRecurringPaymentScreenState.showAddBankAccountCta;
        }
        Alert alert2 = alert;
        boolean z2 = z;
        SourceId sourceId2 = sourceId;
        int i3 = i;
        return setupRecurringPaymentScreenState.copy(platformEntity, str, i3, list, sourceId2, alert2, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final PlatformEntity getPlatform() {
        return this.platform;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRecurringPlanDayOrdinal() {
        return this.recurringPlanDayOrdinal;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSelectedPaymentDay() {
        return this.selectedPaymentDay;
    }

    public final List<Source> component4() {
        return this.sources;
    }

    /* renamed from: component5, reason: from getter */
    public final SourceId getSelectedSourceId() {
        return this.selectedSourceId;
    }

    /* renamed from: component6, reason: from getter */
    public final Alert getAlert() {
        return this.alert;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getShowAddBankAccountCta() {
        return this.showAddBankAccountCta;
    }

    public final SetupRecurringPaymentScreenState copy(PlatformEntity platform, String recurringPlanDayOrdinal, int selectedPaymentDay, List<? extends Source> sources, SourceId selectedSourceId, Alert alert, boolean showAddBankAccountCta) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(recurringPlanDayOrdinal, "recurringPlanDayOrdinal");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(selectedSourceId, "selectedSourceId");
        return new SetupRecurringPaymentScreenState(platform, recurringPlanDayOrdinal, selectedPaymentDay, sources, selectedSourceId, alert, showAddBankAccountCta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetupRecurringPaymentScreenState)) {
            return false;
        }
        SetupRecurringPaymentScreenState setupRecurringPaymentScreenState = (SetupRecurringPaymentScreenState) other;
        return this.platform == setupRecurringPaymentScreenState.platform && Intrinsics.areEqual(this.recurringPlanDayOrdinal, setupRecurringPaymentScreenState.recurringPlanDayOrdinal) && this.selectedPaymentDay == setupRecurringPaymentScreenState.selectedPaymentDay && Intrinsics.areEqual(this.sources, setupRecurringPaymentScreenState.sources) && Intrinsics.areEqual(this.selectedSourceId, setupRecurringPaymentScreenState.selectedSourceId) && this.alert == setupRecurringPaymentScreenState.alert && this.showAddBankAccountCta == setupRecurringPaymentScreenState.showAddBankAccountCta;
    }

    public int hashCode() {
        int hashCode = ((((((((this.platform.hashCode() * 31) + this.recurringPlanDayOrdinal.hashCode()) * 31) + Integer.hashCode(this.selectedPaymentDay)) * 31) + this.sources.hashCode()) * 31) + this.selectedSourceId.hashCode()) * 31;
        Alert alert = this.alert;
        return ((hashCode + (alert == null ? 0 : alert.hashCode())) * 31) + Boolean.hashCode(this.showAddBankAccountCta);
    }

    public String toString() {
        return "SetupRecurringPaymentScreenState(platform=" + this.platform + ", recurringPlanDayOrdinal=" + this.recurringPlanDayOrdinal + ", selectedPaymentDay=" + this.selectedPaymentDay + ", sources=" + this.sources + ", selectedSourceId=" + this.selectedSourceId + ", alert=" + this.alert + ", showAddBankAccountCta=" + this.showAddBankAccountCta + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SetupRecurringPaymentScreenState(PlatformEntity platform, String recurringPlanDayOrdinal, int i, List<? extends Source> sources, SourceId selectedSourceId, Alert alert, boolean z) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(recurringPlanDayOrdinal, "recurringPlanDayOrdinal");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(selectedSourceId, "selectedSourceId");
        this.platform = platform;
        this.recurringPlanDayOrdinal = recurringPlanDayOrdinal;
        this.selectedPaymentDay = i;
        this.sources = sources;
        this.selectedSourceId = selectedSourceId;
        this.alert = alert;
        this.showAddBankAccountCta = z;
    }

    public final PlatformEntity getPlatform() {
        return this.platform;
    }

    public final String getRecurringPlanDayOrdinal() {
        return this.recurringPlanDayOrdinal;
    }

    public final int getSelectedPaymentDay() {
        return this.selectedPaymentDay;
    }

    public final List<Source> getSources() {
        return this.sources;
    }

    public final SourceId getSelectedSourceId() {
        return this.selectedSourceId;
    }

    public final Alert getAlert() {
        return this.alert;
    }

    public final boolean getShowAddBankAccountCta() {
        return this.showAddBankAccountCta;
    }

    /* compiled from: SetupRecurringPaymentScreenState.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source;", "", "id", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "getId", "()Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "Cash", "DirectDebit", "NewBankAccount", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source$Cash;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source$DirectDebit;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source$NewBankAccount;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Source {
        SourceId getId();

        /* compiled from: SetupRecurringPaymentScreenState.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source$Cash;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source;", "<init>", "()V", "id", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "getId", "()Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Cash implements Source {
            public static final Cash INSTANCE = new Cash();
            private static final SourceId id = SourceId.Cash.INSTANCE;
            public static final int $stable = 8;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Cash)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1212266371;
            }

            public String toString() {
                return "Cash";
            }

            private Cash() {
            }

            @Override // com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState.Source
            public SourceId getId() {
                return id;
            }
        }

        /* compiled from: SetupRecurringPaymentScreenState.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source$DirectDebit;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source;", "bankAccountId", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBankAccountId", "()Ljava/lang/String;", "getName", "id", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "getId", "()Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class DirectDebit implements Source {
            public static final int $stable = 8;
            private final String bankAccountId;
            private final SourceId id;
            private final String name;

            public static /* synthetic */ DirectDebit copy$default(DirectDebit directDebit, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = directDebit.bankAccountId;
                }
                if ((i & 2) != 0) {
                    str2 = directDebit.name;
                }
                return directDebit.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getBankAccountId() {
                return this.bankAccountId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final DirectDebit copy(String bankAccountId, String name) {
                Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
                Intrinsics.checkNotNullParameter(name, "name");
                return new DirectDebit(bankAccountId, name);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DirectDebit)) {
                    return false;
                }
                DirectDebit directDebit = (DirectDebit) other;
                return Intrinsics.areEqual(this.bankAccountId, directDebit.bankAccountId) && Intrinsics.areEqual(this.name, directDebit.name);
            }

            public int hashCode() {
                return (this.bankAccountId.hashCode() * 31) + this.name.hashCode();
            }

            public String toString() {
                return "DirectDebit(bankAccountId=" + this.bankAccountId + ", name=" + this.name + ")";
            }

            public DirectDebit(String bankAccountId, String name) {
                Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
                Intrinsics.checkNotNullParameter(name, "name");
                this.bankAccountId = bankAccountId;
                this.name = name;
                this.id = SourceId.DirectDebit.m18230boximpl(SourceId.DirectDebit.m18231constructorimpl(bankAccountId));
            }

            public final String getBankAccountId() {
                return this.bankAccountId;
            }

            public final String getName() {
                return this.name;
            }

            @Override // com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState.Source
            public SourceId getId() {
                return this.id;
            }
        }

        /* compiled from: SetupRecurringPaymentScreenState.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source$NewBankAccount;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source;", "<init>", "()V", "id", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "getId", "()Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NewBankAccount implements Source {
            public static final NewBankAccount INSTANCE = new NewBankAccount();
            private static final SourceId id = SourceId.NewBankAccount.INSTANCE;
            public static final int $stable = 8;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NewBankAccount)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -386084005;
            }

            public String toString() {
                return "NewBankAccount";
            }

            private NewBankAccount() {
            }

            @Override // com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState.Source
            public SourceId getId() {
                return id;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SetupRecurringPaymentScreenState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Alert;", "", "<init>", "(Ljava/lang/String;I)V", "FirstPaymentNextMonth", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Alert {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Alert[] $VALUES;
        public static final Alert FirstPaymentNextMonth = new Alert("FirstPaymentNextMonth", 0);

        private static final /* synthetic */ Alert[] $values() {
            return new Alert[]{FirstPaymentNextMonth};
        }

        public static EnumEntries<Alert> getEntries() {
            return $ENTRIES;
        }

        public static Alert valueOf(String str) {
            return (Alert) Enum.valueOf(Alert.class, str);
        }

        public static Alert[] values() {
            return (Alert[]) $VALUES.clone();
        }

        private Alert(String str, int i) {
        }

        static {
            Alert[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: SetupRecurringPaymentScreenState.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "", "processingTimeInDays", "", "getProcessingTimeInDays", "()I", "Cash", "DirectDebit", "NewBankAccount", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId$Cash;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId$DirectDebit;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId$NewBankAccount;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface SourceId {
        int getProcessingTimeInDays();

        /* compiled from: SetupRecurringPaymentScreenState.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\u0005HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId$Cash;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "<init>", "()V", "processingTimeInDays", "", "getProcessingTimeInDays", "()I", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Cash implements SourceId {
            public static final int $stable = 0;
            public static final Cash INSTANCE = new Cash();
            private static final int processingTimeInDays = 1;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Cash)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1962820318;
            }

            public String toString() {
                return "Cash";
            }

            private Cash() {
            }

            @Override // com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState.SourceId
            public int getProcessingTimeInDays() {
                return processingTimeInDays;
            }
        }

        /* compiled from: SetupRecurringPaymentScreenState.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId$DirectDebit;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "bankAccountId", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getBankAccountId", "()Ljava/lang/String;", "processingTimeInDays", "", "getProcessingTimeInDays-impl", "(Ljava/lang/String;)I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "toString-impl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class DirectDebit implements SourceId {
            private final String bankAccountId;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ DirectDebit m18230boximpl(String str) {
                return new DirectDebit(str);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static String m18231constructorimpl(String bankAccountId) {
                Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
                return bankAccountId;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m18232equalsimpl(String str, Object obj) {
                return (obj instanceof DirectDebit) && Intrinsics.areEqual(str, ((DirectDebit) obj).m18237unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m18233equalsimpl0(String str, String str2) {
                return Intrinsics.areEqual(str, str2);
            }

            /* renamed from: getProcessingTimeInDays-impl, reason: not valid java name */
            public static int m18234getProcessingTimeInDaysimpl(String str) {
                return 12;
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m18235hashCodeimpl(String str) {
                return str.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m18236toStringimpl(String str) {
                return "DirectDebit(bankAccountId=" + str + ")";
            }

            public boolean equals(Object obj) {
                return m18232equalsimpl(this.bankAccountId, obj);
            }

            public int hashCode() {
                return m18235hashCodeimpl(this.bankAccountId);
            }

            public String toString() {
                return m18236toStringimpl(this.bankAccountId);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ String m18237unboximpl() {
                return this.bankAccountId;
            }

            private /* synthetic */ DirectDebit(String str) {
                this.bankAccountId = str;
            }

            public final String getBankAccountId() {
                return this.bankAccountId;
            }

            @Override // com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState.SourceId
            public int getProcessingTimeInDays() {
                return m18234getProcessingTimeInDaysimpl(this.bankAccountId);
            }
        }

        /* compiled from: SetupRecurringPaymentScreenState.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\u0005HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId$NewBankAccount;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;", "<init>", "()V", "processingTimeInDays", "", "getProcessingTimeInDays", "()I", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NewBankAccount implements SourceId {
            public static final int $stable = 0;
            public static final NewBankAccount INSTANCE = new NewBankAccount();
            private static final int processingTimeInDays = 12;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NewBankAccount)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1558609344;
            }

            public String toString() {
                return "NewBankAccount";
            }

            private NewBankAccount() {
            }

            @Override // com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState.SourceId
            public int getProcessingTimeInDays() {
                return processingTimeInDays;
            }
        }
    }
}

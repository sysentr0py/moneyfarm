package com.moneyfarm.sections.account.manageaccount;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: ManageAccountViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "mEntriesLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry;", "entriesLiveData", "Landroidx/lifecycle/LiveData;", "getEntriesLiveData", "()Landroidx/lifecycle/LiveData;", "manageAccountTitle", "", "getManageAccountTitle", "()Ljava/lang/String;", "manageAccountHeaderTitle", "getManageAccountHeaderTitle", "manageAccountCTAEditLabel", "getManageAccountCTAEditLabel", "manageAccountCTADeleteLabel", "getManageAccountCTADeleteLabel", "fetchEntries", "", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ManageAccountViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<List<Entry>> mEntriesLiveData;
    private final UserDataSource userDataSource;

    public ManageAccountViewModel(UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
        this.mEntriesLiveData = new MutableLiveData<>();
    }

    /* compiled from: ManageAccountViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u000b\f\r\u000e\u000f\u0010B\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\b\u0082\u0001\u0006\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry;", "", "mValue", "", "<init>", "(Ljava/lang/String;)V", "label", "getLabel", "()Ljava/lang/String;", "value", "getValue", "BirthDate", "Email", "FirstName", "LastName", "MiddleName", "PhoneNumber", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$BirthDate;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$Email;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$FirstName;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$LastName;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$MiddleName;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$PhoneNumber;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class Entry {
        public static final int $stable = 0;
        private final String mValue;

        public /* synthetic */ Entry(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        private Entry(String str) {
            this.mValue = str;
        }

        /* compiled from: ManageAccountViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$BirthDate;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry;", "value", "", "<init>", "(Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class BirthDate extends Entry {
            public static final int $stable = 0;

            public BirthDate(String str) {
                super(str, null);
            }
        }

        /* compiled from: ManageAccountViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$Email;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry;", "value", "", "<init>", "(Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Email extends Entry {
            public static final int $stable = 0;

            public Email(String str) {
                super(str, null);
            }
        }

        /* compiled from: ManageAccountViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$FirstName;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry;", "value", "", "<init>", "(Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class FirstName extends Entry {
            public static final int $stable = 0;

            public FirstName(String str) {
                super(str, null);
            }
        }

        /* compiled from: ManageAccountViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$LastName;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry;", "value", "", "<init>", "(Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class LastName extends Entry {
            public static final int $stable = 0;

            public LastName(String str) {
                super(str, null);
            }
        }

        /* compiled from: ManageAccountViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$MiddleName;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry;", "value", "", "<init>", "(Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class MiddleName extends Entry {
            public static final int $stable = 0;

            public MiddleName(String str) {
                super(str, null);
            }
        }

        /* compiled from: ManageAccountViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry$PhoneNumber;", "Lcom/moneyfarm/sections/account/manageaccount/ManageAccountViewModel$Entry;", "value", "", "<init>", "(Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class PhoneNumber extends Entry {
            public static final int $stable = 0;

            public PhoneNumber(String str) {
                super(str, null);
            }
        }

        public final String getLabel() {
            if (this instanceof BirthDate) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12767getAccountManageAccountItemBirthDateJxLJQgU(), new MfSParam[0]);
            }
            if (this instanceof Email) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12768getAccountManageAccountItemEmailJxLJQgU(), new MfSParam[0]);
            }
            if (this instanceof FirstName) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12769getAccountManageAccountItemFirstNameJxLJQgU(), new MfSParam[0]);
            }
            if (this instanceof LastName) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12770getAccountManageAccountItemLastNameJxLJQgU(), new MfSParam[0]);
            }
            if (this instanceof MiddleName) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12771getAccountManageAccountItemMiddleNameJxLJQgU(), new MfSParam[0]);
            }
            if (this instanceof PhoneNumber) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12772getAccountManageAccountItemPhoneNumberJxLJQgU(), new MfSParam[0]);
            }
            throw new NoWhenBranchMatchedException();
        }

        public final String getValue() {
            String str = this.mValue;
            if (str == null) {
                return InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
            }
            String str2 = str;
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            String str3 = str2;
            return str3 == null ? InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER : str3;
        }
    }

    public final LiveData<List<Entry>> getEntriesLiveData() {
        return this.mEntriesLiveData;
    }

    public final String getManageAccountTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12763getAccountManageAccountJxLJQgU(), new MfSParam[0]);
    }

    public final String getManageAccountHeaderTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12766getAccountManageAccountHeadingTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getManageAccountCTAEditLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12765getAccountManageAccountCtaEditJxLJQgU(), new MfSParam[0]);
    }

    public final String getManageAccountCTADeleteLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12764getAccountManageAccountCtaDeleteJxLJQgU(), new MfSParam[0]);
    }

    public final void fetchEntries() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ManageAccountViewModel$fetchEntries$1(this, null), 3, null);
    }
}

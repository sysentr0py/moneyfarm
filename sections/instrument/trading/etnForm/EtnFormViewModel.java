package com.moneyfarm.sections.instrument.trading.etnForm;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.etnForm.EtnFormState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: EtnFormViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/etnForm/EtnFormViewModel;", "Landroidx/lifecycle/ViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/etnForm/EtnFormState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "getUserDetail", "", "buildTypeformUrl", "", "baseUrl", "userEntity", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EtnFormViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<EtnFormState> _state;
    private final UserDataSource userDataSource;

    /* compiled from: EtnFormViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public EtnFormViewModel(UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
        this._state = StateFlowKt.MutableStateFlow(EtnFormState.Loading.INSTANCE);
        getUserDetail();
    }

    public final StateFlow<EtnFormState> getState() {
        return this._state;
    }

    private final void getUserDetail() {
        EtnFormState.Error error;
        MutableStateFlow<EtnFormState> mutableStateFlow = this._state;
        UserEntity cachedUserEntity = this.userDataSource.getCachedUserEntity();
        if (cachedUserEntity != null) {
            error = new EtnFormState.OnLoad(buildTypeformUrl(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14975getPortfolioAssetsInstrumentActionQuestionnaireEtnUrlJxLJQgU(), new MfSParam[0]), cachedUserEntity));
        } else {
            error = EtnFormState.Error.INSTANCE;
        }
        mutableStateFlow.tryEmit(error);
    }

    private final String buildTypeformUrl(String baseUrl, UserEntity userEntity) {
        String str;
        Uri.Builder buildUpon = Uri.parse(baseUrl).buildUpon();
        String firstName = userEntity.getPersonalDetails().getFirstName();
        if (firstName != null) {
            buildUpon.encodedFragment("first_name=" + Uri.encode(firstName));
        }
        String encodedFragment = buildUpon.build().getEncodedFragment();
        if (encodedFragment == null) {
            encodedFragment = "";
        }
        String str2 = encodedFragment.length() > 0 ? "&" : "";
        buildUpon.encodedFragment(encodedFragment + str2 + "user_id=" + Uri.encode(userEntity.getExternalId()));
        String encodedFragment2 = buildUpon.build().getEncodedFragment();
        if (encodedFragment2 == null) {
            encodedFragment2 = "";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[userEntity.getPlatform().ordinal()];
        if (i == 1) {
            str = "IT";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "GB";
        }
        buildUpon.encodedFragment(encodedFragment2 + "&country=" + str);
        String encodedFragment3 = buildUpon.build().getEncodedFragment();
        if (encodedFragment3 == null) {
            encodedFragment3 = "";
        }
        buildUpon.encodedFragment(encodedFragment3 + "&asset_class=etn");
        String encodedFragment4 = buildUpon.build().getEncodedFragment();
        String str3 = encodedFragment4 != null ? encodedFragment4 : "";
        buildUpon.encodedFragment(str3 + "&email=" + Uri.encode(userEntity.getContacts().getEmail()));
        String uri = buildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        return uri;
    }
}

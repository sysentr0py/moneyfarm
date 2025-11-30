package com.moneyfarm.sections.mfa.fragments.registerDevice;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.fragments.AbsPage;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: RegisterDeviceIntroFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceIntroFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsInfoFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "infoImage", "", "getInfoImage", "()I", "infoTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "infoCaption", "getInfoCaption-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class RegisterDeviceIntroFragment extends AbsInfoFragment {
    public static final int $stable = 8;
    private final int infoImage = R.drawable.illustration_mfa_devices;
    private final String infoTitle = MfSSmithersKey.INSTANCE.m14353getMfaConnectDeviceIntroTitleJxLJQgU();
    private final String infoCaption = MfSSmithersKey.INSTANCE.m14351getMfaConnectDeviceIntroCaptionJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14352getMfaConnectDeviceIntroConfirmJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDeviceIntroFragment.ctaContinueCallback$lambda$0(RegisterDeviceIntroFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaEnrollmentIntro;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    public int getInfoImage() {
        return this.infoImage;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    /* renamed from: getInfoTitle-JxLJQgU, reason: from getter */
    public String getInfoTitle() {
        return this.infoTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    /* renamed from: getInfoCaption-JxLJQgU, reason: from getter */
    public String getInfoCaption() {
        return this.infoCaption;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDeviceIntroFragment registerDeviceIntroFragment) {
        AbsMFAFragment.Page page;
        AbsPagerWrapperFragment parent = registerDeviceIntroFragment.getParent();
        List<AbsPage> pages = registerDeviceIntroFragment.getParent().getPages();
        if (registerDeviceIntroFragment.getMVM().usePin()) {
            page = AbsMFAFragment.Page.RegisterDevicePassword;
        } else {
            page = AbsMFAFragment.Page.RegisterDeviceRequirePassCode;
        }
        parent.goTo(pages.indexOf(page));
        return Unit.INSTANCE;
    }
}

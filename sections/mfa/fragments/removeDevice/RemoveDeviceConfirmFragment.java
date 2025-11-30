package com.moneyfarm.sections.mfa.fragments.removeDevice;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: RemoveDeviceConfirmFragment.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0015\u0010\rR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0019\u0010\rR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/removeDevice/RemoveDeviceConfirmFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsInfoFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "infoImage", "", "getInfoImage", "()I", "infoTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "infoTitleParams", "", "Lcom/moneyfarm/i18n/MfSParam;", "getInfoTitleParams", "()[Lcom/moneyfarm/i18n/MfSParam;", "infoCaption", "getInfoCaption-JxLJQgU", "infoCaptionParams", "getInfoCaptionParams", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RemoveDeviceConfirmFragment extends AbsInfoFragment {
    public static final int $stable = 8;
    private final int infoImage = R.raw.ic_animated_confirmation;
    private final String infoTitle = MfSSmithersKey.INSTANCE.m16941getSettingsMfaFactorGeneralRemoveSummaryTitleJxLJQgU();
    private final String infoCaption = MfSSmithersKey.INSTANCE.m16940getSettingsMfaFactorGeneralRemoveSummaryDescriptionJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m16939getSettingsMfaFactorGeneralRemoveSummaryCtaConfirmJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.removeDevice.RemoveDeviceConfirmFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RemoveDeviceConfirmFragment.ctaContinueCallback$lambda$0(RemoveDeviceConfirmFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaDisenrollmentCompleted;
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
    public MfSParam[] getInfoTitleParams() {
        MfSParam[] mfSParamArr = new MfSParam[1];
        MfSParam.Key.Value value = MfSParam.Key.Value.INSTANCE;
        AuthEnrollment enrollment = getMVM().getEnrollment();
        mfSParamArr[0] = new MfSParam(value, enrollment != null ? enrollment.getName() : null);
        return mfSParamArr;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    /* renamed from: getInfoCaption-JxLJQgU, reason: from getter */
    public String getInfoCaption() {
        return this.infoCaption;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    public MfSParam[] getInfoCaptionParams() {
        MfSParam[] mfSParamArr = new MfSParam[1];
        MfSParam.Key.Value value = MfSParam.Key.Value.INSTANCE;
        AuthEnrollment enrollment = getMVM().getEnrollment();
        mfSParamArr[0] = new MfSParam(value, enrollment != null ? enrollment.getName() : null);
        return mfSParamArr;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RemoveDeviceConfirmFragment removeDeviceConfirmFragment) {
        FragmentActivity activity = removeDeviceConfirmFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }
}

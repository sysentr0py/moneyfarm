package com.moneyfarm.sections.mfa.fragments.registerDevice;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;

/* compiled from: RegisterDeviceConfirmSmsOnlyFragment.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceConfirmSmsOnlyFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceConfirmFragment;", "<init>", "()V", "infoImage", "", "getInfoImage", "()I", "infoTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "infoCaption", "getInfoCaption-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDeviceConfirmSmsOnlyFragment extends RegisterDeviceConfirmFragment {
    public static final int $stable = 8;
    private final int infoImage = R.raw.ic_animated_confirmation;
    private final String infoTitle = MfSSmithersKey.INSTANCE.m16965getSettingsMfaFactorSmsSummaryTitleJxLJQgU();
    private final String infoCaption = MfSSmithersKey.INSTANCE.m16964getSettingsMfaFactorSmsSummaryDescriptionJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m16963getSettingsMfaFactorSmsSummaryCtaConfirmJxLJQgU();

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceConfirmFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    public int getInfoImage() {
        return this.infoImage;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceConfirmFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    /* renamed from: getInfoTitle-JxLJQgU, reason: from getter */
    public String getInfoTitle() {
        return this.infoTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceConfirmFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    /* renamed from: getInfoCaption-JxLJQgU, reason: from getter */
    public String getInfoCaption() {
        return this.infoCaption;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceConfirmFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }
}

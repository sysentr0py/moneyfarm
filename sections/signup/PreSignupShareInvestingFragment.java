package com.moneyfarm.sections.signup;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.signup.uimodel.PreSignupScreenUiModel;
import kotlin.Metadata;

/* compiled from: PreSignupFragment.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/signup/PreSignupShareInvestingFragment;", "Lcom/moneyfarm/sections/signup/AbsPreSignupFragment;", "<init>", "()V", "getData", "Lcom/moneyfarm/sections/signup/uimodel/PreSignupScreenUiModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PreSignupShareInvestingFragment extends AbsPreSignupFragment {
    public static final int $stable = 8;

    @Override // com.moneyfarm.sections.signup.AbsPreSignupFragment
    public PreSignupScreenUiModel getData() {
        return getViewModel().getPreSignupShareInvestingData();
    }
}

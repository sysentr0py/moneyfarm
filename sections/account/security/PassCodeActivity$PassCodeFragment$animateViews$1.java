package com.moneyfarm.sections.account.security;

import android.animation.Animator;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.account.security.PassCodeActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PassCodeActivity.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/moneyfarm/sections/account/security/PassCodeActivity$PassCodeFragment$animateViews$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "onAnimationCancel", "onAnimationRepeat", "onAnimationEnd", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PassCodeActivity$PassCodeFragment$animateViews$1 implements Animator.AnimatorListener {
    final /* synthetic */ View $inView;
    final /* synthetic */ View $outView;
    final /* synthetic */ PassCodeActivity.PassCodeFragment this$0;

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PassCodeActivity$PassCodeFragment$animateViews$1(View view, View view2, PassCodeActivity.PassCodeFragment passCodeFragment) {
        this.$outView = view;
        this.$inView = view2;
        this.this$0 = passCodeFragment;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.$outView.setVisibility(4);
        this.$inView.setVisibility(0);
        this.$inView.animate().setDuration(250L).alpha(1.0f).setListener(null);
        View view = this.$inView;
        final PassCodeActivity.PassCodeFragment passCodeFragment = this.this$0;
        view.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.account.security.PassCodeActivity$PassCodeFragment$animateViews$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PassCodeActivity$PassCodeFragment$animateViews$1.onAnimationEnd$lambda$0(PassCodeActivity.PassCodeFragment.this);
            }
        }, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnimationEnd$lambda$0(PassCodeActivity.PassCodeFragment passCodeFragment) {
        PassCodeActivity.PassCodeFragment.setup$default(passCodeFragment, passCodeFragment.getView(), false, 2, null);
    }
}

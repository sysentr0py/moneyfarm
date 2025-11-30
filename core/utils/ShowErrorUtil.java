package com.moneyfarm.core.utils;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShowErrorUtil.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\nJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/core/utils/ShowErrorUtil;", "", "errorView", "Landroid/widget/TextView;", "<init>", "(Landroid/widget/TextView;)V", "showLaterRunner", "Lcom/moneyfarm/core/utils/ShowErrorUtil$ShowLaterRunner;", "getShowLaterRunner", "showLater", "", "error", "", "show", "hide", "", "ShowLaterRunner", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ShowErrorUtil {
    public static final int $stable = 8;
    private final TextView errorView;
    private ShowLaterRunner showLaterRunner;

    public ShowErrorUtil(TextView errorView) {
        Intrinsics.checkNotNullParameter(errorView, "errorView");
        this.errorView = errorView;
        show(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShowLaterRunner getShowLaterRunner() {
        return this.showLaterRunner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ShowErrorUtil.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001BB\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0013\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR,\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/core/utils/ShowErrorUtil$ShowLaterRunner;", "Ljava/lang/Runnable;", "error", "", "show", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "getShowLaterRunner", "Lkotlin/Function0;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getError", "()Ljava/lang/String;", "getShow", "()Lkotlin/jvm/functions/Function1;", "getGetShowLaterRunner", "()Lkotlin/jvm/functions/Function0;", "run", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ShowLaterRunner implements Runnable {
        private final String error;
        private final Function0<ShowLaterRunner> getShowLaterRunner;
        private final Function1<String, Unit> show;

        /* JADX WARN: Multi-variable type inference failed */
        public ShowLaterRunner(String error, Function1<? super String, Unit> show, Function0<ShowLaterRunner> getShowLaterRunner) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(show, "show");
            Intrinsics.checkNotNullParameter(getShowLaterRunner, "getShowLaterRunner");
            this.error = error;
            this.show = show;
            this.getShowLaterRunner = getShowLaterRunner;
        }

        public final String getError() {
            return this.error;
        }

        public final Function0<ShowLaterRunner> getGetShowLaterRunner() {
            return this.getShowLaterRunner;
        }

        public final Function1<String, Unit> getShow() {
            return this.show;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Intrinsics.areEqual(this.getShowLaterRunner.invoke(), this)) {
                this.show.invoke(this.error);
            }
        }
    }

    public final void showLater(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        hide();
        ShowLaterRunner showLaterRunner = new ShowLaterRunner(error, new ShowErrorUtil$showLater$2(this), new ShowErrorUtil$showLater$1(this));
        this.showLaterRunner = showLaterRunner;
        this.errorView.postDelayed(showLaterRunner, 1000L);
    }

    public final void show(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.errorView.setText(error);
        this.showLaterRunner = null;
        show(true);
    }

    public final void hide() {
        this.showLaterRunner = null;
        show(false);
    }

    private final void show(boolean show) {
        this.errorView.setVisibility(show ? 0 : 4);
    }
}

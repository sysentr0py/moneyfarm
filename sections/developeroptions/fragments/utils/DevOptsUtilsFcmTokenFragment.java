package com.moneyfarm.sections.developeroptions.fragments.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.messaging.FirebaseMessaging;
import com.moneyfarm.R;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsUtilsFcmTokenFragment.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/utils/DevOptsUtilsFcmTokenFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsUtilsFcmTokenFragment extends Fragment {
    public static final int $stable = 8;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.FcmToken;
        ScrollView scrollView = new ScrollView(container.getContext());
        LinearLayout linearLayout = new LinearLayout(scrollView.getContext());
        LinearLayout linearLayout2 = linearLayout;
        isNotAttached.setupPadding(linearLayout2, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin16));
        linearLayout.setOrientation(1);
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context);
        cellFormItemSelectionDetailed.setLabelText("Current FCM Token (tap to copy)");
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsFcmTokenFragment$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                DevOptsUtilsFcmTokenFragment.onCreateView$lambda$4$lambda$3$lambda$2$lambda$1(CellFormItemSelectionDetailed.this, task);
            }
        });
        linearLayout.addView(cellFormItemSelectionDetailed);
        scrollView.addView(linearLayout2);
        Unit unit = Unit.INSTANCE;
        return DeveloperOptionsActivity.INSTANCE.setupView(this, mode, inflater, container, scrollView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4$lambda$3$lambda$2$lambda$1(CellFormItemSelectionDetailed cellFormItemSelectionDetailed, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            final String str = (String) task.getResult();
            cellFormItemSelectionDetailed.setText(str);
            cellFormItemSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsFcmTokenFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DevOptsUtilsFcmTokenFragment.onCreateView$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(str, view);
                }
            });
            return;
        }
        cellFormItemSelectionDetailed.setText("Unable to fetch FCM token");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(String str, View view) {
        Object systemService = view.getContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("FCM Token", str));
        Snackbar.make(view, "FCM Token copied to clipboard", -1).show();
    }
}

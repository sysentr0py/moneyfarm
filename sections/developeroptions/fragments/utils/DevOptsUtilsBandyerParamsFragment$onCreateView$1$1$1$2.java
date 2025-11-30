package com.moneyfarm.sections.developeroptions.fragments.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bandyer.android_sdk.client.Completion;
import com.google.android.material.snackbar.Snackbar;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsUtilsBandyerParamsFragment.kt */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/moneyfarm/sections/developeroptions/fragments/utils/DevOptsUtilsBandyerParamsFragment$onCreateView$1$1$1$2", "Lcom/bandyer/android_sdk/client/Completion;", "", "success", "", "data", "error", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsUtilsBandyerParamsFragment$onCreateView$1$1$1$2 implements Completion<String> {
    final /* synthetic */ LinearLayout $this_apply;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DevOptsUtilsBandyerParamsFragment$onCreateView$1$1$1$2(LinearLayout linearLayout) {
        this.$this_apply = linearLayout;
    }

    @Override // com.bandyer.android_sdk.client.Completion
    public void error(Exception exc) {
        Completion.DefaultImpls.error(this, exc);
    }

    @Override // com.bandyer.android_sdk.client.Completion
    public void success(final String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinearLayout linearLayout = this.$this_apply;
        Context context = this.$this_apply.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context);
        cellFormItemSelectionDetailed.setLabelText("Current accessToken (tap to copy)");
        cellFormItemSelectionDetailed.setText(data);
        cellFormItemSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsBandyerParamsFragment$onCreateView$1$1$1$2$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsUtilsBandyerParamsFragment$onCreateView$1$1$1$2.success$lambda$1$lambda$0(data, view);
            }
        });
        linearLayout.addView(cellFormItemSelectionDetailed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void success$lambda$1$lambda$0(String str, View view) {
        Object systemService = view.getContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("accessToken", str));
        Snackbar.make(view, "accessToken copied to clipboard", -1).show();
    }

    @Override // com.bandyer.android_sdk.client.Completion
    public void error(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        LinearLayout linearLayout = this.$this_apply;
        Context context = this.$this_apply.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context);
        cellFormItemSelectionDetailed.setLabelText("Current accessToken");
        cellFormItemSelectionDetailed.setText("Unable to fetch the accessToken from the Bandyer SDK. An unknown error occurred.");
        linearLayout.addView(cellFormItemSelectionDetailed);
    }
}

package com.moneyfarm.dialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.ITrackableScreen;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.p002enum.PortfolioAction;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioactions.RenamePortfolioApplicationActivity;
import defpackage.getReadableAddress;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioApplicationOptionsDialog.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH\u0016JK\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u001026\u0010\u0011\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00140\u00130\u0012\"\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00140\u0013¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/dialogs/PortfolioApplicationOptionsDialog;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "applicationId", "", "applicationName", "actions", "", "Lcom/moneyfarm/data/enum/PortfolioAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "onDelete", "", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "show", "view", "Landroid/view/View;", "extraOptions", "", "Lkotlin/Pair;", "Lkotlin/Function0;", "(Landroid/view/View;[Lkotlin/Pair;)V", "rename", "context", "Landroid/content/Context;", "delete", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class PortfolioApplicationOptionsDialog implements ITrackableScreen {
    public static final int $stable = 8;
    private final List<PortfolioAction> actions;
    private final String applicationId;
    private final String applicationName;

    public abstract void onDelete();

    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioApplicationOptionsDialog(String applicationId, String applicationName, List<? extends PortfolioAction> actions) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.applicationId = applicationId;
        this.applicationName = applicationName;
        this.actions = actions;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    public final void show(final View view, final Pair<String, ? extends Function0<Unit>>... extraOptions) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(extraOptions, "extraOptions");
        ArrayList arrayList = new ArrayList();
        PopupMenu popupMenu$default = isNotAttached.getPopupMenu$default(view, 0, 2, null);
        ArrayList arrayList2 = new ArrayList(extraOptions.length);
        for (Pair<String, ? extends Function0<Unit>> pair : extraOptions) {
            arrayList2.add(popupMenu$default.getMenu().add(pair.getFirst()));
        }
        arrayList.addAll(arrayList2);
        List<PortfolioAction> list = this.actions;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PortfolioAction portfolioAction : list) {
            arrayList3.add(popupMenu$default.getMenu().add(0, portfolioAction.ordinal(), 0, MfS.INSTANCE.m12700smithersCeaDx_A(getReadableAddress.getLabel(portfolioAction), new MfSParam[0])));
        }
        arrayList.addAll(arrayList3);
        if (arrayList.isEmpty()) {
            return;
        }
        Trackers.Companion.trackScreen$default(Trackers.INSTANCE, getTrackableScreen(), null, null, null, 8, null);
        popupMenu$default.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.moneyfarm.dialogs.PortfolioApplicationOptionsDialog$$ExternalSyntheticLambda1
            @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                boolean show$lambda$3;
                show$lambda$3 = PortfolioApplicationOptionsDialog.show$lambda$3(PortfolioApplicationOptionsDialog.this, view, extraOptions, menuItem);
                return show$lambda$3;
            }
        });
        popupMenu$default.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean show$lambda$3(PortfolioApplicationOptionsDialog portfolioApplicationOptionsDialog, View view, Pair[] pairArr, MenuItem menuItem) {
        Pair pair;
        Function0 function0;
        int itemId = menuItem.getItemId();
        if (itemId == PortfolioAction.Delete.ordinal()) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            portfolioApplicationOptionsDialog.delete(context);
            return true;
        }
        if (itemId == PortfolioAction.Rename.ordinal()) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            portfolioApplicationOptionsDialog.rename(context2);
            return true;
        }
        int length = pairArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                pair = null;
                break;
            }
            pair = pairArr[i];
            if (Intrinsics.areEqual(pair.getFirst(), menuItem.getTitle())) {
                break;
            }
            i++;
        }
        if (pair == null || (function0 = (Function0) pair.getSecond()) == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    private final void rename(Context context) {
        RenamePortfolioApplicationActivity.INSTANCE.launch(context, this.applicationId, this.applicationName);
    }

    public final void delete(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14926getPortfolioActionsDeletePortfolioAlertTitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, this.applicationName)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14925getPortfolioActionsDeletePortfolioAlertMessageJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, this.applicationName)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13901getGenericCtaDeleteJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.dialogs.PortfolioApplicationOptionsDialog$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PortfolioApplicationOptionsDialog.this.onDelete();
            }
        }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
    }
}

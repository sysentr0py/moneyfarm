package com.moneyfarm.composeext.permissions;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.App;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: PermissionsRequester.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/composeext/permissions/PermissionsRequester;", "", "requestPermissions", "", "", "Lcom/moneyfarm/composeext/permissions/PermissionRequestResult;", App.JsonKeys.APP_PERMISSIONS, "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "compose-ext_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public interface PermissionsRequester {
    Object requestPermissions(List<String> list, Continuation<? super Map<String, ? extends PermissionRequestResult>> continuation);
}

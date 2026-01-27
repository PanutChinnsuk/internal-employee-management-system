package com.project.api.dto.useraccount;

import com.project.core.enumlist.AccessLevel;


public class UserAccountInternalUpdateDTO {






    private AccessLevel accessLevel;


    private Boolean isActive;




    public UserAccountInternalUpdateDTO() {
        super();
    }







    public AccessLevel getAccessLevel() {
        return accessLevel;
    }

    public Boolean getActive() {
        return isActive;
    }








    public void setAccessLevel(AccessLevel accessLevel) {
        this.accessLevel = accessLevel;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }




}

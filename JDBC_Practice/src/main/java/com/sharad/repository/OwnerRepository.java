package com.sharad.repository;

import java.util.List;

import com.sharad.dto.OwnerDTO;

/**
 * @author sharad1606
 *
 */
public interface OwnerRepository {
	void saveOwner(OwnerDTO owner);

	OwnerDTO findOwner(int ownerId);

	void updatePetDetails(int ownerId, String petName);

	void deleteOwner(int ownerId);

	List<OwnerDTO> findAllOwners();
}
